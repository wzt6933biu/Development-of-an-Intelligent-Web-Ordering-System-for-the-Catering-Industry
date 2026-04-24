package com.sun5hine.bieyun.service.admin;

import com.github.pagehelper.Page;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.vo.AllOrderListVO;
import com.sun5hine.bieyun.pojo.vo.PageVO;


public interface AllOrderService {
    PageVO<AllOrderListVO> list(ListDTO listDTO);

    void update(Order order);
}
