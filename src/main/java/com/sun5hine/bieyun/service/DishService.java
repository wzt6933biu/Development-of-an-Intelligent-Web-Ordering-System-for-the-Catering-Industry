package com.sun5hine.bieyun.service;

import com.sun5hine.bieyun.pojo.dto.DishListDTO;
import com.sun5hine.bieyun.pojo.entity.Dish;
import com.sun5hine.bieyun.pojo.result.PageResult;
import com.sun5hine.bieyun.pojo.vo.DishListVO;

public interface DishService {
    PageResult<DishListVO> list(DishListDTO dishListDTO);

    void add(Dish dish) throws Exception;

    void update(Dish dish);

    void delete(Integer id);
}
