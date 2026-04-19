package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.MerchantLoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/merchant")
@Slf4j
public class MerchantLoginCtrl {
    private MerchantLoginService merchantLoginService;
    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO){
        log.info("商户登录");
        String token = merchantLoginService.login();
        if (token != null){
            return Result.success(token);
        }
        return Result.error();
    }
}
