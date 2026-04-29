package com.sun5hine.bieyun.pojo.entity;


import lombok.Data;

import java.util.List;


@Data
public class MerchantAiContextData {
    private List<TopDish> topDishes;
    private StatsOverview statsOverview;
}
