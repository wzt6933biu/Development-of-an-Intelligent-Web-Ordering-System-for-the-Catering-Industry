package com.sun5hine.bieyun.ctrl.wxuser;

import com.sun5hine.bieyun.pojo.dto.WxAiChatDTO;
import com.sun5hine.bieyun.pojo.entity.UserPreferences;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.AiChatVO;
import com.sun5hine.bieyun.utils.DoubaoAiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/wxuser/ai")
@Slf4j
public class WxAiCtrl {

    @Autowired
    private DoubaoAiService doubaoAiService;

    /**
     * AI点餐助手对话接口
     */
    @PostMapping("/chat")
    public Result chat(@RequestBody WxAiChatDTO chatDTO) {
        log.info("========== 小程序AI对话 ==========");
        log.info("用户问题: {}", chatDTO.getMessage());

        if (chatDTO.getData() != null) {
            if (chatDTO.getData().getAvailableDishes() != null) {
                log.info("传入的可用菜品数量: {}", chatDTO.getData().getAvailableDishes().size());
                chatDTO.getData().getAvailableDishes().forEach(dish ->
                        log.info("  菜品: id={}, name={}, price={}", dish.getId(), dish.getName(), dish.getPrice())
                );
            }
        }
        try {
            // 构建系统提示词
            String systemPrompt = buildSystemPrompt();

            // 构建用户消息
            String userMessage = buildUserMessage(chatDTO);

            // 调用AI
            String aiResponse = doubaoAiService.chat(systemPrompt, userMessage);

            // 解析AI响应
            Map<String, Object> parsedResponse = doubaoAiService.parseAiResponse(aiResponse);

            // 构建返回结果
            AiChatVO result = buildWxResponse(parsedResponse);

            return Result.success(result);
        } catch (Exception e) {
            log.error("用户AI对话异常", e);
            return Result.error("AI服务异常，请稍后重试");
        }
    }

    /**
     * 获取用户偏好
     */
    @GetMapping("/preferences")
    public Result getUserPreferences() {
        Map<String, Object> preferences = new HashMap<>();
        preferences.put("avoidIngredients", new ArrayList<>());
        preferences.put("spicyLevel", "medium");
        preferences.put("priceRange", Map.of("min", 15, "max", 60));
        
        return Result.success(preferences);
    }

    /**
     * 获取订单摘要
     */
    @GetMapping("/order-summary")
    public Result getOrderSummary(@RequestParam(defaultValue = "10") Integer limit) {
        Map<String, Object> result = new HashMap<>();
        
        List<Map<String, Object>> favoriteDishes = new ArrayList<>();
        Map<String, Object> dish1 = new HashMap<>();
        dish1.put("name", "红烧肉");
        dish1.put("orderCount", 5);
        favoriteDishes.add(dish1);
        
        Map<String, Object> dish2 = new HashMap<>();
        dish2.put("name", "麻婆豆腐");
        dish2.put("orderCount", 3);
        favoriteDishes.add(dish2);
        
        result.put("favoriteDishes", favoriteDishes);
        
        return Result.success(result);
    }

    /**
     * 获取招牌菜列表
     */
    @GetMapping("/dish/signature")
    public Result getSignatureDishes(@RequestParam(required = false, defaultValue = "1") Integer merchantId) {
        Map<String, Object> result = new HashMap<>();
        
        List<Map<String, Object>> signatureDishes = new ArrayList<>();
        
        Map<String, Object> dish1 = new HashMap<>();
        dish1.put("id", 1);
        dish1.put("name", "招牌烤鸭");
        dish1.put("price", 88.0);
        dish1.put("sales", 120);
        dish1.put("rating", 4.8);
        dish1.put("tags", Arrays.asList("招牌", "必点"));
        dish1.put("image", "/images/duck.jpg");
        signatureDishes.add(dish1);
        
        Map<String, Object> dish2 = new HashMap<>();
        dish2.put("id", 2);
        dish2.put("name", "清蒸鲈鱼");
        dish2.put("price", 58.0);
        dish2.put("sales", 80);
        dish2.put("rating", 4.9);
        dish2.put("tags", Arrays.asList("清淡", "招牌"));
        dish2.put("image", "/images/fish.jpg");
        signatureDishes.add(dish2);
        
        result.put("signatureDishes", signatureDishes);
        
        return Result.success(result);
    }

    /**
     * 构建系统提示词
     */
    private String buildSystemPrompt() {
        StringBuilder prompt = new StringBuilder();
        prompt.append("你是餐饮点餐助手。根据用户偏好和历史订单推荐菜品。\n\n");
        prompt.append("重要原则：\n");
        prompt.append("1. 你是诚实的助手，回答必须完全基于我提供的 availableDishes 列表\n");
        prompt.append("2. 绝对禁止编造任何未在 availableDishes 中出现的菜品、价格或信息\n");
        prompt.append("3. recommendations 里的每个 dishId 必须来自 availableDishes\n");
        prompt.append("4. 如果用户问的菜不在 availableDishes 中，回复'本店暂时没有这道菜'，然后推荐现有菜品\n");
        prompt.append("5. 生成 JSON 前必须自我检查：recommendations 里每个 dishId 是否都在 availableDishes 中？找不到就替换\n\n");
        prompt.append("技术要求：\n");
        prompt.append("1. 返回 JSON 格式，包含 content、recommendations、actions 三个字段\n");
        prompt.append("2. content 支持 HTML 标签：<br/>换行，<strong>加粗\n");
        prompt.append("3. recommendations 是推荐菜品数组，每个菜品包含 dishId、name、price、image、reason、confidence\n");
        prompt.append("4. actions 是按钮数组，每个按钮包含 label、type、action、payload\n");
        prompt.append("5. 忌口食材绝对不推荐\n");
        prompt.append("6. action 类型：add-to-cart（payload 为 dishId）、goto-signature、view-order-history、more-recommendations\n");
        prompt.append("7. 必须至少提供一个 add-to-cart 按钮\n\n");
        prompt.append("返回示例：\n");
        prompt.append("{\"content\":\"推荐...\",\"recommendations\":[{\"dishId\":1,\"name\":\"招牌烤鸭\",\"price\":88,\"image\":\"/duck.jpg\",\"reason\":\"本店招牌\",\"confidence\":0.95}],\"actions\":[{\"label\":\"加入\",\"type\":\"success\",\"action\":\"add-to-cart\",\"payload\":\"1\"}]}");

        return prompt.toString();
    }

    /**
     * 构建用户消息
     */
    private String buildUserMessage(WxAiChatDTO chatDTO) {
        StringBuilder message = new StringBuilder();
        message.append("用户问题：").append(chatDTO.getMessage()).append("\n\n");

        if (chatDTO.getData() != null) {
            // 传入真实可用菜品列表
            if (chatDTO.getData().getAvailableDishes() != null && !chatDTO.getData().getAvailableDishes().isEmpty()) {
                message.append("本店可用菜品列表（必须从这里推荐）：\n");
                chatDTO.getData().getAvailableDishes().forEach(dish -> {
                    message.append("- ID:").append(dish.getId())
                           .append(" 名称:").append(dish.getName())
                           .append(" 价格:").append(dish.getPrice()).append("元\n");
                });
                message.append("\n");
            }
            
            if (chatDTO.getData().getUserPreferences() != null) {
                UserPreferences prefs = chatDTO.getData().getUserPreferences();
                message.append("用户偏好：\n");
                if (prefs.getAvoidIngredients() != null && !prefs.getAvoidIngredients().isEmpty()) {
                    message.append("- 忌口：").append(String.join("、", prefs.getAvoidIngredients())).append("\n");
                }
                if (prefs.getSpicyLevel() != null) {
                    message.append("- 辣度偏好：").append(prefs.getSpicyLevel()).append("\n");
                }
                if (prefs.getPriceRange() != null) {
                    message.append("- 价格区间：").append(prefs.getPriceRange().getMin())
                            .append("-").append(prefs.getPriceRange().getMax()).append("元\n");
                }
                message.append("\n");
            }

            if (chatDTO.getData().getRecentOrders() != null && !chatDTO.getData().getRecentOrders().isEmpty()) {
                message.append("最近点过的菜品：\n");
                chatDTO.getData().getRecentOrders().forEach(order -> {
                    message.append("- ").append(order.getDishName());
                    if (order.getRemark() != null) {
                        message.append("（备注：").append(order.getRemark()).append("）");
                    }
                    message.append("\n");
                });
                message.append("\n");
            }

            if (chatDTO.getData().getSignatureDishes() != null && !chatDTO.getData().getSignatureDishes().isEmpty()) {
                message.append("店铺招牌菜：\n");
                chatDTO.getData().getSignatureDishes().forEach(dish -> {
                    message.append("- ").append(dish.getName())
                            .append("：").append(dish.getPrice()).append("元");
                    if (dish.getSales() != null) {
                        message.append("，销量").append(dish.getSales());
                    }
                    if (dish.getRating() != null) {
                        message.append("，评分").append(dish.getRating());
                    }
                    message.append("\n");
                });
                message.append("\n");
            }

            if (chatDTO.getData().getCurrentCart() != null && !chatDTO.getData().getCurrentCart().isEmpty()) {
                message.append("当前购物车：\n");
                chatDTO.getData().getCurrentCart().forEach(item -> {
                    message.append("- ").append(item.getName())
                            .append(" x").append(item.getQuantity())
                            .append("，").append(item.getPrice()).append("元\n");
                });
                message.append("\n");
            }
        }

        message.append("请根据以上信息进行个性化推荐，只能推荐 availableDishes 列表中的菜品。");

        return message.toString();
    }

    /**
     * 构建用户端响应
     */
    private AiChatVO buildWxResponse(Map<String, Object> parsedResponse) {
        String content = (String) parsedResponse.getOrDefault("content", "抱歉，暂时无法提供推荐");

        List<AiChatVO.Recommendation> recommendations = new ArrayList<>();
        if (parsedResponse.containsKey("recommendations")) {
            List<Map<String, Object>> recsList = (List<Map<String, Object>>) parsedResponse.get("recommendations");
            for (Map<String, Object> recMap : recsList) {
                Object dishIdObj = recMap.get("dishId");
                Integer dishId = null;
                if (dishIdObj != null) {
                    if (dishIdObj instanceof Number) {
                        dishId = ((Number) dishIdObj).intValue();
                    } else if (dishIdObj instanceof String) {
                        try {
                            dishId = Integer.parseInt((String) dishIdObj);
                        } catch (NumberFormatException e) {
                            log.warn("无法解析 dishId: {}", dishIdObj);
                        }
                    }
                }
                
                Object priceObj = recMap.get("price");
                Double price = null;
                if (priceObj != null) {
                    if (priceObj instanceof Number) {
                        price = ((Number) priceObj).doubleValue();
                    } else if (priceObj instanceof String) {
                        try {
                            price = Double.parseDouble((String) priceObj);
                        } catch (NumberFormatException e) {
                            log.warn("无法解析 price: {}", priceObj);
                        }
                    }
                }
                
                Object confidenceObj = recMap.get("confidence");
                Double confidence = null;
                if (confidenceObj != null) {
                    if (confidenceObj instanceof Number) {
                        confidence = ((Number) confidenceObj).doubleValue();
                    } else if (confidenceObj instanceof String) {
                        try {
                            confidence = Double.parseDouble((String) confidenceObj);
                        } catch (NumberFormatException e) {
                            log.warn("无法解析 confidence: {}", confidenceObj);
                        }
                    }
                }
                
                recommendations.add(AiChatVO.Recommendation.builder()
                        .dishId(dishId)
                        .name((String) recMap.get("name"))
                        .price(price)
                        .image((String) recMap.get("image"))
                        .reason((String) recMap.get("reason"))
                        .confidence(confidence)
                        .build());
            }
        }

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
                .recommendations(recommendations)
                .actions(actions)
                .build();
    }
}
