package com.sun5hine.bieyun.service.merchant.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.OrderMapper;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.vo.PageVO;
import com.sun5hine.bieyun.pojo.vo.OrderListVO;
import com.sun5hine.bieyun.service.merchant.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public PageVO<OrderListVO> list(ListDTO listDTO) {
        PageHelper.startPage(listDTO.getPage(), listDTO.getPageSize());
        List<OrderListVO> queryResult = orderMapper.list(listDTO);
        
        Map<Integer, OrderListVO> orderMap = new LinkedHashMap<>();
        for (OrderListVO vo : queryResult) {
            Integer orderId = vo.getId();
            if (!orderMap.containsKey(orderId)) {
                if (vo.getItems() == null) {
                    vo.setItems(new ArrayList<>());
                }
                orderMap.put(orderId, vo);
            } else {
                if (vo.getItems() != null && !vo.getItems().isEmpty()) {
                    orderMap.get(orderId).getItems().addAll(vo.getItems());
                }
            }
        }
        
        List<OrderListVO> mergedList = new ArrayList<>(orderMap.values());
        long total = ((Page<?>) queryResult).getTotal();
        
        return new PageVO<>(total, mergedList);
    }

    @Override
    public void update(Order order) {
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.update(order);
    }
}
