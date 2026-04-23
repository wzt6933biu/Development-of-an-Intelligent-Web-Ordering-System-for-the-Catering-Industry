package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.result.PageResult;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.OrderListVO;
import com.sun5hine.bieyun.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/merchant/order")
@Slf4j
public class OrderCtrl {

    @Autowired
    private OrderService orderService;

    @RequestMapping("/list")
    public Result list(ListDTO listDTO){
        log.info("商户获取订单列表");
        return Result.success(orderService.list(listDTO));
    }
}
