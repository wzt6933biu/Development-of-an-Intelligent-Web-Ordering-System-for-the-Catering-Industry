package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.LoginVO;
import com.sun5hine.bieyun.service.MerchantLoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/merchant")
@Slf4j
public class MerchantLoginCtrl {
    private MerchantLoginService merchantLoginService;
    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO){
        log.info("商户登录");
        LoginVO login = merchantLoginService.login(loginDTO);
        if (login != null){
            return Result.success(login);
        }
        return Result.error("用户名或密码错误");
    }
    @PostMapping("/register")
    public Result register(@RequestBody RegisDTO regisDTO){
        log.info("商户注册");
        merchantLoginService.register(regisDTO);
        return Result.success();
    }
}
