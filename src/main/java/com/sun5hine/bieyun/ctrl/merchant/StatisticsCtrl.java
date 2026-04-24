package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.merchant.StatisticsService;
import com.sun5hine.bieyun.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/merchant/statistics")
@Slf4j
public class StatisticsCtrl {

    @Autowired
    private StatisticsService statisticsService;

    @GetMapping("/amount")
    public Result StatisticsList(ListDTO listDTO) {
        log.info("商户获取统计列表");
        listDTO.setMerchantId(CurrentHolder.getCurrentId());
        return Result.success(statisticsService.StatisticsList(listDTO));
    }
}
