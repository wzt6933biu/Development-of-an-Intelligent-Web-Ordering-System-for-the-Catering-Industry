package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Sales;
import com.sun5hine.bieyun.pojo.vo.StatisticsListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StatisticsMapper {

    StatisticsListVO statistics(ListDTO listDTO);

    List<Sales> list(ListDTO listDTO);
}
