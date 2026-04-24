package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.vo.AllOrderListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AllOrderMapper {

    List<AllOrderListVO> list(ListDTO listDTO);

    @Update("update ordered set status = #{status} where id = #{id}")
    void update(Order order);
}
