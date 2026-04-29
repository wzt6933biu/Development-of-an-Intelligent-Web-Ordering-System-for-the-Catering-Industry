package com.sun5hine.bieyun.pojo.entity;

import lombok.Data;

@Data
public class DishSalesRow {
    private Integer id;
    private String name;
    private String category;
    private Integer sales;
    private Double income;
}
