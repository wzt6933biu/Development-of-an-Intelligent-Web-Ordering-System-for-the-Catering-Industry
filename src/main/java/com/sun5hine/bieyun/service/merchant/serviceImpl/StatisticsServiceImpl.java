package com.sun5hine.bieyun.service.merchant.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.StatisticsMapper;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Sales;
import com.sun5hine.bieyun.pojo.vo.StatisticsVO;
import com.sun5hine.bieyun.service.merchant.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisticsServiceImpl implements StatisticsService{

    @Autowired
    private StatisticsMapper statisticsMapper;

    @Override
    public StatisticsVO StatisticsList(ListDTO listDTO) {
        // 1. 获取概览数据
        StatisticsVO vo = statisticsMapper.statistics(listDTO);
        
        // 防止数据库为空时返回 null 导致报错
        if (vo == null) {
            vo = new StatisticsVO();
            vo.setOrder(0);
            vo.setMoney(0.0);
            vo.setTotalOrder(0);
            vo.setTotalMoney(0.0);
        }

        // 2. 获取分页列表
        PageHelper.startPage(listDTO.getPage(), listDTO.getPageSize());
        List<Sales> salesList = statisticsMapper.list(listDTO);
        Page<Sales> page = (Page<Sales>) salesList;

        vo.setRows(page.getResult());
        vo.setTotal(page.getTotal());
        
        return vo;
    }
}
