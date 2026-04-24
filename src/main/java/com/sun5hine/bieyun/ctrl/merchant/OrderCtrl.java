package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.merchant.OrderService;
import com.sun5hine.bieyun.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/merchant/order")
@Slf4j
public class OrderCtrl {

    @Autowired
    private OrderService orderService;

    @GetMapping("/list")
    public Result list(ListDTO listDTO){
        log.info("商户获取订单列表");
        listDTO.setMerchantId(CurrentHolder.getCurrentId());
        return Result.success(orderService.list(listDTO));
    }

    @PostMapping("/updateStatus")
    public Result update(@RequestBody Order order) {
        log.info("商户更新订单");
        try {
            orderService.update(order);
            return Result.success();
        } catch (Exception e) {
            log.error("更新订单失败", e);
            return Result.error(e.getMessage());
        }
    }

}
