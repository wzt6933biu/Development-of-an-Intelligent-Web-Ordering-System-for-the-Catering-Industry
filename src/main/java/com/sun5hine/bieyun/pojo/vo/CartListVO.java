package com.sun5hine.bieyun.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartListVO {
    private Integer id;
    private Integer dishId;
    private String dishName;
    private Integer count;
    private Double price;
    private String image;
}
