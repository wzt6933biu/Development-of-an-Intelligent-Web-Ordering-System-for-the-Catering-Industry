package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private String avatar;
    private String username;
    private String password;
    private String phone;
    private Integer role;
    private Integer status;
    private LocalDateTime createTime;
}
