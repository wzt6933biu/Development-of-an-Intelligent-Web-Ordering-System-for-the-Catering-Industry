package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.vo.OrderListVO;
import lombok.Data;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface OrderMapper {
    List<OrderListVO> list(ListDTO listDTO);

    @Update("update ordered set status = #{status} where id = #{id}")
    void update(Order order);
}
