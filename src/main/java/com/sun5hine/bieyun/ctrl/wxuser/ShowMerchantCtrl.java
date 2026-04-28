package com.sun5hine.bieyun.ctrl.wxuser;

import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.wxuser.ShowMerchantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wxuser/merchant/list")
@Slf4j
public class ShowMerchantCtrl {

    @Autowired
    private ShowMerchantService showMerchantService;

    @GetMapping
    public Result list() {
        log.info("显示商户列表");
        return Result.success(showMerchantService.list());
    }
}
