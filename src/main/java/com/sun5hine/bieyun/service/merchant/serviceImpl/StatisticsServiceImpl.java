package com.sun5hine.bieyun.service.merchant.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.StatisticsMapper;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.DishSalesRow;
import com.sun5hine.bieyun.pojo.entity.Sales;
import com.sun5hine.bieyun.pojo.vo.StatisticsVO;
import com.sun5hine.bieyun.pojo.vo.StatisticsAmountVO;
import com.sun5hine.bieyun.service.merchant.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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

    @Override
    public StatisticsAmountVO getStatisticsAmount(Integer page, Integer pageSize, String sortField, String sortOrder, String key) {
        // 构建ListDTO
        ListDTO listDTO = new ListDTO();
        listDTO.setPage(page != null ? page : 1);
        listDTO.setPageSize(pageSize != null ? pageSize : 10);
        listDTO.setSortField(sortField);
        listDTO.setSortOrder(sortOrder);
        listDTO.setKey(key);
        
        // 获取统计数据
        StatisticsVO statsVO = statisticsMapper.statistics(listDTO);
        
        if (statsVO == null) {
            statsVO = new StatisticsVO();
            statsVO.setOrder(0);
            statsVO.setMoney(0.0);
            statsVO.setTotalOrder(0);
            statsVO.setTotalMoney(0.0);
        }
        
        // 获取菜品销量排行
        PageHelper.startPage(listDTO.getPage(), listDTO.getPageSize());
        List<Sales> salesList = statisticsMapper.list(listDTO);
        Page<Sales> pageResult = (Page<Sales>) salesList;
        
        // 转换为StatisticsAmountVO
        StatisticsAmountVO amountVO = new StatisticsAmountVO();
        amountVO.setOrder(statsVO.getOrder());
        amountVO.setMoney(statsVO.getMoney());
        amountVO.setTotalOrder(statsVO.getTotalOrder());
        amountVO.setTotalMoney(statsVO.getTotalMoney());
        amountVO.setTotal((int) pageResult.getTotal());
        
        // 转换rows
        List<DishSalesRow> rows = pageResult.getResult().stream()
                .map(sales -> {
                    DishSalesRow row = new DishSalesRow();
                    row.setId(sales.getId());
                    row.setName(sales.getName());
                    row.setCategory(sales.getCategory());
                    row.setSales(sales.getSales());
                    row.setIncome(sales.getIncome());
                    return row;
                })
                .collect(Collectors.toList());
        
        amountVO.setRows(rows);
        
        return amountVO;
    }
}
