package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Dish {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer merchantId;
    private String name;
    private Double price;
    private Integer categoryId;
    private String description;
    private Integer status;
    private String image;
    private LocalDateTime createTime;
}
