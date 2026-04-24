package com.sun5hine.bieyun.ctrl.admin;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.admin.MerchantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/merchant")
@Slf4j
public class MerchantCtrl {

    @Autowired
    private MerchantService merchantService;

    @GetMapping("/list")
    public Result list(ListDTO listDTO) {
        log.info("商户列表");
        return Result.success(merchantService.list(listDTO));
    }

    @PutMapping("/status")
    public Result update(@RequestBody User user) {
        log.info("更改状态");
        merchantService.update(user);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除商户");
        merchantService.delete(id);
        return Result.success();
    }

}
