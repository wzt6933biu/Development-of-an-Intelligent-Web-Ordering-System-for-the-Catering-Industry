package com.sun5hine.bieyun.pojo.vo;

import com.sun5hine.bieyun.pojo.entity.OrderItem;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderListVO {
    private Integer id;
    private Integer merchantId;
    private Integer wxuserID;
    private String userName;
    private Integer seatNumber;
    private Double total;
    private Integer status;
    private String comment;
    private LocalDateTime createTime;
    private List<OrderItem> items;
}
