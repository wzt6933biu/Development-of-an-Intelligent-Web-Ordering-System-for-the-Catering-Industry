package com.sun5hine.bieyun.ctrl.wxuser;

import com.sun5hine.bieyun.pojo.dto.WxOrderDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.WxOrderListVO;
import com.sun5hine.bieyun.service.wxuser.WxOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/wxuser/order")
@Slf4j
public class WxOrderCtrl {
    @Autowired
    private WxOrderService wxOrderService;

    @PostMapping("/create")
    public Result create(@RequestBody WxOrderDTO wxOrderDTO) {
        log.info("创建订单");
        try {
            wxOrderService.create(wxOrderDTO);
            return Result.success();
        } catch (Exception e) {
            log.error("创建订单失败", e);
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/list")
    public Result list(@RequestParam(required = false) Long merchantId) {
        log.info("获取订单列表, merchantId: {}", merchantId);
        List<WxOrderListVO> orders = wxOrderService.list(merchantId);
        return Result.success(orders);
    }

    @PostMapping("/cancel")
    public Result cancel(@RequestBody Map<String, Integer> params) {
        log.info("取消订单");
        try {
            Integer orderId = params.get("id");
            if (orderId == null) {
                return Result.error("订单ID不能为空");
            }
            wxOrderService.cancel(orderId);
            return Result.success();
        } catch (Exception e) {
            log.error("取消订单失败", e);
            return Result.error(e.getMessage());
        }
    }
}
