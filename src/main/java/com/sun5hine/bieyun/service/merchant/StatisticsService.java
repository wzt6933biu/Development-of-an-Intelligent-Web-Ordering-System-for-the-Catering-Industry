package com.sun5hine.bieyun.service.merchant;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.vo.StatisticsVO;

public interface StatisticsService {

    StatisticsVO StatisticsList(ListDTO listDTO);
}
