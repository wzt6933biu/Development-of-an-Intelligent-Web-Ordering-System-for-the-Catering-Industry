package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Wxuser {
    private Integer id;
    private String openid;
    private String username;
    private String avatar;
    private Integer status;
    private LocalDateTime createTime;
}
