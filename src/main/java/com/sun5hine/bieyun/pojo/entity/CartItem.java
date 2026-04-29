package com.sun5hine.bieyun.pojo.entity;

import lombok.Data;

@Data
public class CartItem {
    private Integer id;
    private String name;
    private Double price;
    private Integer quantity;
}
