package com.sun5hine.bieyun.service.wxuser.serviceImpl;

import com.sun5hine.bieyun.mapper.CartMapper;
import com.sun5hine.bieyun.mapper.WxOrderMapper;
import com.sun5hine.bieyun.pojo.dto.WxOrderDTO;
import com.sun5hine.bieyun.pojo.vo.WxOrderListVO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.entity.OrderItem;
import com.sun5hine.bieyun.pojo.vo.CartListVO;
import com.sun5hine.bieyun.service.wxuser.WxOrderService;
import com.sun5hine.bieyun.utils.CurrentHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class WxOrderServiceImpl implements WxOrderService {
    @Autowired
    private WxOrderMapper wxOrderMapper;

    @Autowired
    private CartMapper cartMapper;

    @Override
    @Transactional
    public void create(WxOrderDTO wxOrderDTO) {
        Integer wxuserId = CurrentHolder.getCurrentId();
        if (wxuserId == null) {
            throw new RuntimeException("用户未登录");
        }

        if (wxOrderDTO.getItems() == null || wxOrderDTO.getItems().isEmpty()) {
            throw new RuntimeException("订单菜品不能为空");
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0.0;

        for (OrderItem item : wxOrderDTO.getItems()) {
            CartListVO dishInfo = cartMapper.getDishById(item.getDishId().intValue());
            if (dishInfo == null) {
                throw new RuntimeException("菜品不存在: " + item.getDishId());
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setDishId(item.getDishId().intValue());
            orderItem.setCount(item.getCount());
            orderItem.setPrice(dishInfo.getPrice());

            totalAmount += dishInfo.getPrice() * item.getCount();
            orderItems.add(orderItem);
        }

        Order order = new Order();
        order.setMerchantId(wxOrderDTO.getMerchantId().intValue());
        order.setWxuserID(wxuserId);
        order.setTotal(totalAmount);
        order.setSeatNumber(wxOrderDTO.getSeatNumber());
        order.setComment(wxOrderDTO.getComment());
        order.setStatus(0);

        wxOrderMapper.insertOrder(order);

        for (OrderItem item : orderItems) {
            item.setOrderId(order.getId());
        }
        wxOrderMapper.insertOrderItems(orderItems);
    }


    @Override
    public List<WxOrderListVO> list(Long merchantId) {
        Integer wxuserId = CurrentHolder.getCurrentId();
        if (wxuserId == null) {
            throw new RuntimeException("用户未登录");
        }

        List<WxOrderListVO> orders = wxOrderMapper.selectOrderList(wxuserId, merchantId);

        for (WxOrderListVO order : orders) {
            List<OrderItem> items = wxOrderMapper.selectOrderItemsByOrderId(order.getId());
            order.setItems(items);
        }

        return orders;
    }

    @Override
    @Transactional
    public void cancel(Integer orderId) {
        Integer wxuserId = CurrentHolder.getCurrentId();
        if (wxuserId == null) {
            throw new RuntimeException("用户未登录");
        }

        if (orderId == null) {
            throw new RuntimeException("订单ID不能为空");
        }

        Order order = wxOrderMapper.selectOrderById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        if (!order.getWxuserID().equals(wxuserId)) {
            throw new RuntimeException("无权操作此订单");
        }

        if (order.getStatus() != 0) {
            throw new RuntimeException("只能取消待处理的订单");
        }

        wxOrderMapper.updateOrderStatus(orderId, 2);
    }
}
