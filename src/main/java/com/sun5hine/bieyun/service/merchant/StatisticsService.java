package com.sun5hine.bieyun.service.merchant;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.vo.StatisticsVO;
import com.sun5hine.bieyun.pojo.vo.StatisticsAmountVO;

public interface StatisticsService {

    StatisticsVO StatisticsList(ListDTO listDTO);
    
    StatisticsAmountVO getStatisticsAmount(Integer page, Integer pageSize, String sortField, String sortOrder, String key);
}
