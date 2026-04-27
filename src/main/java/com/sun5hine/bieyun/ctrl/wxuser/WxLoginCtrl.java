package com.sun5hine.bieyun.ctrl.wxuser;

import com.sun5hine.bieyun.pojo.dto.WxLoginDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.wxuser.WxLoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wxuser")
@Slf4j
public class WxLoginCtrl {

    @Autowired
    private WxLoginService wxLoginService;

    @PostMapping("/login")
    public Result login(@RequestBody WxLoginDTO wxLoginDTO) {
        log.info("微信用户登录");
        try {
            return Result.success(wxLoginService.login(wxLoginDTO));
        } catch (Exception e) {
            log.error("微信登录失败", e);
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/info")
    public Result info() {
        log.info("获取微信用户信息");
        try {
            return Result.success(wxLoginService.info());
        } catch (Exception e) {
            log.error("获取微信用户信息失败", e);
            return Result.error(e.getMessage());
        }
    }

}
