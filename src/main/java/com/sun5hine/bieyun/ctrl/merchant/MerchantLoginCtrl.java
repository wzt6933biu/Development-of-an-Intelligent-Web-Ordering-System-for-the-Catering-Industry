package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.LoginVO;
import com.sun5hine.bieyun.service.merchant.MerchantLoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/merchant")
@Slf4j
public class MerchantLoginCtrl {

    @Autowired
    private MerchantLoginService merchantLoginService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO) {
        log.info("商户登录");
        try {
            LoginVO login = merchantLoginService.login(loginDTO);
            if (login != null) {
                return Result.success(login);
            }
            return Result.error("用户名或密码错误");
        } catch (Exception e) {
            log.error("登录失败", e);
            return Result.error("登录失败：" + e.getMessage());
        }
    }

    @PostMapping("/register")
    public Result register(@RequestBody RegisDTO regisDTO) {
        log.info("商户注册");
        try {
            merchantLoginService.register(regisDTO);
            return Result.success("注册成功");
        } catch (DuplicateKeyException e) {
            log.warn("注册失败 - 手机号已存在: {}", regisDTO.getPhone());
            return Result.error("该手机号已注册");
        } catch (Exception e) {
            log.error("注册失败", e);
            return Result.error("注册失败：" + e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result update(@RequestBody User user) {
        log.info("商户修改信息");
        System.out.println(user.getUsername());
        System.out.println(user.getAvatar());
        try {
            merchantLoginService.update(user);
            return Result.success("修改成功");
        } catch (Exception e) {
            log.error("修改失败", e);
            return Result.error("修改失败：" + e.getMessage());
        }
    }
}
