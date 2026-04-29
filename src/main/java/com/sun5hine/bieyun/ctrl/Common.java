package com.sun5hine.bieyun.ctrl;

import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/common")
@Slf4j
public class Common {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("上传文件");
        String url =aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        return Result.success(url);
    }

    @PostMapping("/wxuser/upload")
    public Result wxupload(MultipartFile file) throws Exception {
        log.info("上传微信头像");
        String url =aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        return Result.success(url);
    }
    @PostMapping("/merchant/upload")
    public Result merchantupload(MultipartFile file) throws Exception {
        log.info("上传文件");
        String url =aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        return Result.success(url);
    }
}
