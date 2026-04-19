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
    private String name;
    private Double price;
    private Integer categoryId;
    private Integer status;
    private String img;
    private LocalDateTime createTime;
}
