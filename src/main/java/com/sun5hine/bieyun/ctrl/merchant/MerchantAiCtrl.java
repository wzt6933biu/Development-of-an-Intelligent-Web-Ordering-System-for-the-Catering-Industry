package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.MerchantAiChatDTO;
import com.sun5hine.bieyun.pojo.dto.StatisticsQueryDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.AiChatVO;
import com.sun5hine.bieyun.pojo.vo.StatisticsAmountVO;
import com.sun5hine.bieyun.service.merchant.MerchantAiService;
import com.sun5hine.bieyun.service.merchant.StatisticsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/merchant/ai")
@Slf4j
public class MerchantAiCtrl {

    @Autowired
    private MerchantAiService merchantAiService;

    @Autowired
    private StatisticsService statisticsService;

    @PostMapping("/chat")
    public Result chat(@RequestBody MerchantAiChatDTO chatDTO) {
        try {
            AiChatVO result = merchantAiService.chat(chatDTO);
            return Result.success(result);
        } catch (Exception e) {
            log.error("商家AI对话异常", e);
            return Result.error("AI服务异常，请稍后重试");
        }
    }

    @GetMapping("/statistics/amount")
    public Result getStatistics(StatisticsQueryDTO queryDTO) {
        try {
            StatisticsAmountVO stats = statisticsService.getStatisticsAmount(
                    queryDTO.getPage(),
                    queryDTO.getPageSize(),
                    queryDTO.getSortField(),
                    queryDTO.getSortOrder(),
                    queryDTO.getKey()
            );
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取统计数据异常", e);
            return Result.error("获取统计数据失败");
        }
    }
}
