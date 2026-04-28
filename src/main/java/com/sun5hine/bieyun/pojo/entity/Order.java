package com.sun5hine.bieyun.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer merchantId;
    private Integer wxuserID;
    private Double total;
    private Integer seatNumber;
    private String comment;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
