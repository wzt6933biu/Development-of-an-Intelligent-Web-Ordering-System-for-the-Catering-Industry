package com.sun5hine.bieyun.mapper;


import com.sun5hine.bieyun.pojo.dto.DishListDTO;
import com.sun5hine.bieyun.pojo.entity.Dish;
import com.sun5hine.bieyun.pojo.vo.DishListVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishMapper {

    List<DishListVO> list(DishListDTO dishListDTO);

    @Select("select count(*) from dish where name = #{name}")
    Integer countByName(String name);

    @Insert("insert into dish(name,price,category_id,description,status,image,create_time) values(#{name},#{price},#{categoryId},#{description},#{status},#{image},#{createTime})")
    void add(Dish dish);
}
