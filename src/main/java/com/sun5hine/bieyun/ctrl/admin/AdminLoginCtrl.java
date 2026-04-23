package com.sun5hine.bieyun.ctrl.admin;


import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.LoginVO;
import com.sun5hine.bieyun.service.admin.AdminLoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@Slf4j
public class AdminLoginCtrl {

    @Autowired
    private AdminLoginService adminLoginService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO) {
        log.info("管理员登录");
        try {
            LoginVO login = adminLoginService.login(loginDTO);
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
        log.info("管理员注册");
        try {
            adminLoginService.register(regisDTO);
            return Result.success("注册成功");
        } catch (DuplicateKeyException e) {
            log.warn("注册失败 - 手机号已存在: {}", regisDTO.getPhone());
            return Result.error("该手机号已注册");
        } catch (Exception e) {
            log.error("注册失败", e);
            return Result.error("注册失败：" + e.getMessage());
        }
    }
}
