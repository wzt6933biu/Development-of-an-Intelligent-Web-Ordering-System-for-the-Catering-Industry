package com.sun5hine.bieyun.pojo.vo;

import com.sun5hine.bieyun.pojo.entity.DishSalesRow;
import lombok.Data;
import java.util.List;

@Data
public class StatisticsAmountVO {
    private Integer order;
    private Double money;
    private Integer totalOrder;
    private Double totalMoney;
    private List<DishSalesRow> rows;
    private Integer total;
}
