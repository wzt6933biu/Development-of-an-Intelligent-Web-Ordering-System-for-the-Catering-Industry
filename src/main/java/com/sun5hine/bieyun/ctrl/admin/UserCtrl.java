package com.sun5hine.bieyun.ctrl.admin;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.admin.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/user")
@Slf4j
public class UserCtrl {

    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public Result list(ListDTO listDTO) {
        log.info("用户列表");
        return Result.success(userService.list(listDTO));
    }

    @PutMapping("/status")
    public Result update(@RequestBody User user) {
        log.info("更改状态");
        userService.update(user);
        return Result.success();
    }

}
