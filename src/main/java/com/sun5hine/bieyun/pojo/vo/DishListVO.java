package com.sun5hine.bieyun.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DishListVO {
    private Integer id;
    private String name;
    private Double price;
    private Integer categoryId;
    private String categoryName;
    private String description;
    private Integer status;
    private String image;
    private LocalDateTime createTime;
}
