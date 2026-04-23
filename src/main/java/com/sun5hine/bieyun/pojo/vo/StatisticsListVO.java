package com.sun5hine.bieyun.pojo.vo;

import com.sun5hine.bieyun.pojo.entity.Sales;
import lombok.Data;

import java.util.List;

@Data
public class StatisticsListVO {
    private Integer order;
    private Double money;
    private Integer totalOrder;
    private Double totalMoney;
    private Long total;
    private List<Sales> rows;
}
