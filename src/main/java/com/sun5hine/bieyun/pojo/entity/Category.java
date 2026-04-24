package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Category {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer merchantId;
    private String name;
}
