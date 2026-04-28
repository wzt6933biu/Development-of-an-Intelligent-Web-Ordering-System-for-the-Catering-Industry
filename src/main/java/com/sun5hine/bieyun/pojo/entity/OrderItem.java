package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer orderId;
    private Integer dishId;
    private String name;
    private Integer count;
    private Double price;
    private LocalDateTime createTime;
}
