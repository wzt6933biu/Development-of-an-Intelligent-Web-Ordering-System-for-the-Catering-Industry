package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer wxuserId;
    private Integer dishId;
    private Integer count;
    private Double price;
    private LocalDateTime createTime;
}
