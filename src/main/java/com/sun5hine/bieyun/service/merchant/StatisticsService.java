package com.sun5hine.bieyun.service.merchant;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.vo.StatisticsListVO;

public interface StatisticsService {

    StatisticsListVO StatisticsList(ListDTO listDTO);
}
