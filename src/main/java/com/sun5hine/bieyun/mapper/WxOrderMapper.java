package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.entity.OrderItem;
import com.sun5hine.bieyun.pojo.vo.WxOrderListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WxOrderMapper {
    void insertOrder(Order order);

    void insertOrderItems(List<OrderItem> orderItems);

    List<WxOrderListVO> selectOrderList(@Param("wxuserId") Integer wxuserId, @Param("merchantId") Long merchantId);

    List<OrderItem> selectOrderItemsByOrderId(Integer orderId);

    Order selectOrderById(Integer orderId);

    void updateOrderStatus(@Param("orderId") Integer orderId, @Param("status") Integer status);
}

