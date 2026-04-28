package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Sales {
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String name;
    private String category;
    private Integer sales;
    private Double income;
}
