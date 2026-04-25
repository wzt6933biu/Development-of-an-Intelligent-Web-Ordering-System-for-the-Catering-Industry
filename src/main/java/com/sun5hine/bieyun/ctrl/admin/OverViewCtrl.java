package com.sun5hine.bieyun.ctrl.admin;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.admin.OverViewService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/overview")
@Slf4j
public class OverViewCtrl {

    @Autowired
    private OverViewService overViewService;

    @GetMapping
    public Result overview(ListDTO listDTO) {
        log.info("获取总览信息");
        return Result.success(overViewService.overview(listDTO));
    }

}
