package com.sun5hine.bieyun.service.merchant;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.vo.PageVO;
import com.sun5hine.bieyun.pojo.vo.OrderListVO;

public interface OrderService {
    PageVO<OrderListVO> list(ListDTO listDTO);

    void update(Order order);
}
