package com.sun5hine.bieyun.pojo.dto;

import com.sun5hine.bieyun.pojo.entity.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WxOrderDTO {
    private Long merchantId;
    private Integer seatNumber;
    private String comment;
    private List<OrderItem> items;

}
