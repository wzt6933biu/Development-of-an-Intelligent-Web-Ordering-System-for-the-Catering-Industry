package com.sun5hine.bieyun.pojo.vo;

import com.sun5hine.bieyun.pojo.entity.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WxOrderListVO {
    private Integer id;
    private String merchantName;
    private Double total;
    private Integer status;
    private LocalDateTime createTime;
    private List<OrderItem> items;
}
