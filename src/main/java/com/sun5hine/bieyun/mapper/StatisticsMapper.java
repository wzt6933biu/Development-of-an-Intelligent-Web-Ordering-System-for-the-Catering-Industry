package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.entity.Sales;
import com.sun5hine.bieyun.pojo.vo.StatisticsListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StatisticsMapper {

    StatisticsListVO statistics();

    List<Sales> list();
}
