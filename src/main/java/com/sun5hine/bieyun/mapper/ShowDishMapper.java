package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.entity.Category;
import com.sun5hine.bieyun.pojo.entity.Dish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ShowDishMapper {

    @Select("select * from category where merchant_id = #{merchantId}")
    List<Category> selectCategory(Integer merchantId);

    @Select("select * from dish where merchant_id = #{merchantId}")
    List<Dish> selectDish(Integer merchantId);
}
