package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Shops {
    private static final long serialVersionUID = 1L;
    private String name;
    private Integer orderCount;
    private Double income;
}
