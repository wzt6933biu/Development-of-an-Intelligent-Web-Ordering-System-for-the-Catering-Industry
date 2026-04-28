package com.sun5hine.bieyun.pojo.vo;


import com.sun5hine.bieyun.pojo.entity.Category;
import com.sun5hine.bieyun.pojo.entity.Dish;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowDishVO {
    private List<Category> categories;
    private List<Dish> dishes;
}
