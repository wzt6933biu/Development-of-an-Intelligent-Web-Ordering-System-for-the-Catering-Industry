package com.sun5hine.bieyun.service.merchant;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Dish;
import com.sun5hine.bieyun.pojo.vo.PageVO;
import com.sun5hine.bieyun.pojo.vo.DishListVO;

public interface DishService {
    PageVO<DishListVO> list(ListDTO listDTO);

    void add(Dish dish) throws Exception;

    void update(Dish dish);

    void delete(Integer id);
}
