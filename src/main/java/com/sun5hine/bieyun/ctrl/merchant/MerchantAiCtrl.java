package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.MerchantAiChatDTO;
import com.sun5hine.bieyun.pojo.entity.MerchantAiContextData;
import com.sun5hine.bieyun.pojo.entity.StatsOverview;
import com.sun5hine.bieyun.pojo.entity.TopDish;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.AiChatVO;
import com.sun5hine.bieyun.pojo.vo.StatisticsAmountVO;
import com.sun5hine.bieyun.service.merchant.StatisticsService;
import com.sun5hine.bieyun.utils.DoubaoAiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/merchant/ai")
@Slf4j
public class MerchantAiCtrl {

    @Autowired
    private DoubaoAiService doubaoAiService;

    @Autowired
    private StatisticsService statisticsService;

    /**
     * AI智能对话接口
     */
    @PostMapping("/chat")
    public Result chat(@RequestBody MerchantAiChatDTO chatDTO) {
        long startTime = System.currentTimeMillis();
        log.info("========== AI对话请求开始 ==========");
        log.info("用户问题: {}", chatDTO.getMessage());

        try {
            // 如果没有传入数据，自动从数据库获取
            if (chatDTO.getData() == null || chatDTO.getData().getTopDishes() == null) {
                log.info("前端未传入数据，自动从数据库获取...");
                StatisticsAmountVO stats = statisticsService.getStatisticsAmount(1, 5, "sales", "DESC", null);

                MerchantAiContextData contextData = new MerchantAiContextData();

                // 转换销量排行
                if (stats.getRows() != null && !stats.getRows().isEmpty()) {
                    List<TopDish> topDishes = stats.getRows().stream()
                            .limit(5)
                            .map(row -> {
                                TopDish dish = new TopDish();
                                dish.setId(row.getId());
                                dish.setName(row.getName());
                                dish.setSales(row.getSales());
                                dish.setIncome(row.getIncome());
                                return dish;
                            })
                            .collect(Collectors.toList());
                    contextData.setTopDishes(topDishes);
                }

                // 设置经营概览
                StatsOverview statsOverview = new StatsOverview();
                statsOverview.setTodayOrder(stats.getOrder());
                statsOverview.setTodayMoney(stats.getMoney());
                contextData.setStatsOverview(statsOverview);

                chatDTO.setData(contextData);
                log.info("自动获取数据成功：今日订单={}, 今日营收={}", stats.getOrder(), stats.getMoney());
            }

            // 构建系统提示词
            String systemPrompt = buildSystemPrompt(chatDTO);

            // 构建用户消息
            String userMessage = buildUserMessage(chatDTO);

            // 调用AI
            String aiResponse = doubaoAiService.chat(systemPrompt, userMessage);

            // 解析AI响应
            Map<String, Object> parsedResponse = doubaoAiService.parseAiResponse(aiResponse);

            // 构建返回结果
            AiChatVO result = buildMerchantResponse(parsedResponse);

            long endTime = System.currentTimeMillis();
            log.info("========== AI对话请求完成，耗时: {} ms ==========", (endTime - startTime));

            return Result.success(result);
        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            log.error("商家AI对话异常，耗时: {} ms", (endTime - startTime), e);
            return Result.error("AI服务异常，请稍后重试");
        }
    }

    /**
     * 获取统计数据（用于AI分析）
     */
    @GetMapping("/statistics/amount")
    public Result getStatistics(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String sortField,
            @RequestParam(required = false) String sortOrder,
            @RequestParam(required = false) String key) {

        try {
            StatisticsAmountVO stats = statisticsService.getStatisticsAmount(
                    page, pageSize, sortField, sortOrder, key
            );
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取统计数据异常", e);
            return Result.error("获取统计数据失败");
        }
    }

    /**
     * 构建系统提示词
     */
    private String buildSystemPrompt(MerchantAiChatDTO chatDTO) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("你是餐饮经营助手。根据提供的销量和营收数据，分析经营状况并推荐新菜。\n\n");
        prompt.append("要求：\n");
        prompt.append("1. 返回JSON格式，包含content和actions字段\n");
        prompt.append("2. content支持HTML标签：<br/>换行，<strong>加粗\n");
        prompt.append("3. actions是按钮数组，每个按钮包含label、type、action、payload\n");
        prompt.append("4. 推荐新菜时必须提供copy-desc按钮，payload为菜品简介\n");
        prompt.append("5. 必须提供goto-dish按钮引导添加菜品\n");
        prompt.append("6. action类型：goto-dish、copy-desc、edit-dish\n\n");
        prompt.append("返回示例：\n");
        prompt.append("{\"content\":\"建议...\",\"actions\":[{\"label\":\"复制简介\",\"type\":\"primary\",\"action\":\"copy-desc\",\"payload\":\"简介\"},{\"label\":\"去添加\",\"type\":\"success\",\"action\":\"goto-dish\"}]}");

        return prompt.toString();
    }

    /**
     * 构建用户消息
     */
    private String buildUserMessage(MerchantAiChatDTO chatDTO) {
        StringBuilder message = new StringBuilder();
        message.append("用户问题：").append(chatDTO.getMessage()).append("\n\n");

        if (chatDTO.getData() != null) {
            if (chatDTO.getData().getStatsOverview() != null) {
                StatsOverview stats = chatDTO.getData().getStatsOverview();
                message.append("今日经营数据：\n");
                message.append("- 订单数：").append(stats.getTodayOrder()).append("单\n");
                message.append("- 营收：").append(stats.getTodayMoney()).append("元\n\n");
            }

            if (chatDTO.getData().getTopDishes() != null && !chatDTO.getData().getTopDishes().isEmpty()) {
                message.append("销量排行前").append(chatDTO.getData().getTopDishes().size()).append("的菜品：\n");
                chatDTO.getData().getTopDishes().forEach(dish -> {
                    message.append("- ").append(dish.getName())
                            .append("：销量").append(dish.getSales())
                            .append("，销售额").append(dish.getIncome()).append("元\n");
                });
                message.append("\n");
            }
        }

        message.append("请根据以上数据进行分析并给出建议。");

        return message.toString();
    }

    /**
     * 构建商家端响应
     */
    private AiChatVO buildMerchantResponse(Map<String, Object> parsedResponse) {
        String content = (String) parsedResponse.getOrDefault("content", "抱歉，暂时无法提供建议");

        List<AiChatVO.Action> actions = new ArrayList<>();
        if (parsedResponse.containsKey("actions")) {
            List<Map<String, Object>> actionsList = (List<Map<String, Object>>) parsedResponse.get("actions");
            for (Map<String, Object> actionMap : actionsList) {
                actions.add(AiChatVO.Action.builder()
                        .label((String) actionMap.get("label"))
                        .type((String) actionMap.get("type"))
                        .action((String) actionMap.get("action"))
                        .payload((String) actionMap.get("payload"))
                        .build());
            }
        }

        return AiChatVO.builder()
                .content(content)
                .actions(actions)
                .build();
    }
}
