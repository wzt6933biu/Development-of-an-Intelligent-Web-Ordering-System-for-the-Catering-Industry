package com.sun5hine.bieyun.ctrl.wxuser;

import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.wxuser.ShowDishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wxuser/dish/list")
@Slf4j
public class ShowDishCtrl {

    @Autowired
    private ShowDishService showDishService;

    @GetMapping
    public Result list(@RequestParam Integer merchantId) {
        log.info("显示菜品列表");
        return Result.success(showDishService.list(merchantId));
    }
}
