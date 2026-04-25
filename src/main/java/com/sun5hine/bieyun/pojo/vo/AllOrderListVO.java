package com.sun5hine.bieyun.pojo.vo;

import com.sun5hine.bieyun.pojo.entity.OrderItem;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class AllOrderListVO {
    private Integer id;
    private Integer userID;
    private String userName;
    private Integer merchantID;
    private String merchantName;
    private Double money;
    private Integer status;
    private String comment;
    private LocalDateTime createTime;
    private List<OrderItem> items;
}
