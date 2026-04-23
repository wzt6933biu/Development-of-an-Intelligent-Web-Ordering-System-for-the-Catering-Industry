package com.sun5hine.bieyun.service;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.result.PageResult;
import com.sun5hine.bieyun.pojo.vo.OrderListVO;

public interface OrderService {
    PageResult<OrderListVO> list(ListDTO listDTO);

    void update(Order order);
}
