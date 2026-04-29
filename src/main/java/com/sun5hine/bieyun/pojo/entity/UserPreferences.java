package com.sun5hine.bieyun.pojo.entity;

import lombok.Data;
import java.util.List;

@Data
public class UserPreferences {
    private List<String> avoidIngredients;
    private String spicyLevel;
    private PriceRange priceRange;
}
