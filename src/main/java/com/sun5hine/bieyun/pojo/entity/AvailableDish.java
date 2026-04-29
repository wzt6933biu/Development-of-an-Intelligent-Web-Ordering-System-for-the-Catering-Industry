package com.sun5hine.bieyun.pojo.entity;

import lombok.Data;

@Data
public class AvailableDish {
    private Integer id;
    private String name;
    private Double price;
    private Integer categoryId;
}
