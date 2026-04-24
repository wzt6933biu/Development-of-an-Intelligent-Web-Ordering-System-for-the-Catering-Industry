package com.sun5hine.bieyun.ctrl.admin;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.PageVO;
import com.sun5hine.bieyun.service.admin.AllOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/order")
@Slf4j
public class AllOrderCtrl {
    @Autowired
    private AllOrderService allOrderService;

    @GetMapping("/list")
    public Result list(ListDTO listDTO) {
        log.info("获取所有订单列表");
        return Result.success(allOrderService.list(listDTO));
    }

    @PutMapping("/status")
    public Result update(@RequestBody Order order) {
        log.info("更新订单");
        allOrderService.update(order);
        return Result.success();
    }
}
