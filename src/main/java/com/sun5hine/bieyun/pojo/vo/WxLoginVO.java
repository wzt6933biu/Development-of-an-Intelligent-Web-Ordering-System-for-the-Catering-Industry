package com.sun5hine.bieyun.pojo.vo;

import com.sun5hine.bieyun.pojo.entity.Wxuser;
import lombok.Data;

@Data
public class WxLoginVO {
    private String token;
    private Wxuser userInfo;
}
