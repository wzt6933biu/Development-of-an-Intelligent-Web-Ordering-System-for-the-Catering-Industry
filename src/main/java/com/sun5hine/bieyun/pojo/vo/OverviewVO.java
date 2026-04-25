package com.sun5hine.bieyun.pojo.vo;

import com.sun5hine.bieyun.pojo.entity.Shops;
import lombok.Data;

import java.util.List;

@Data
public class OverviewVO {
    private Integer merchantNumber;
    private Integer userNumber;
    private Integer orderNumber;
    private Double totalMoney;
    private Long total;
    private List<Shops> shopList;
}
