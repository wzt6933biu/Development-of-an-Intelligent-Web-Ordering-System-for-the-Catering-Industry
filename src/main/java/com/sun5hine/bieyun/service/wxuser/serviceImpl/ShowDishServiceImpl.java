package com.sun5hine.bieyun.service.wxuser.serviceImpl;

import com.sun5hine.bieyun.mapper.ShowDishMapper;
import com.sun5hine.bieyun.pojo.entity.Category;
import com.sun5hine.bieyun.pojo.entity.Dish;
import com.sun5hine.bieyun.pojo.vo.ShowDishVO;
import com.sun5hine.bieyun.service.wxuser.ShowDishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowDishServiceImpl implements ShowDishService {

    @Autowired
    private ShowDishMapper showDishMapper;

    @Override
    public ShowDishVO list(Integer merchantId) {
        List<Category> categories = showDishMapper.selectCategory(merchantId);
        List<Dish> dishes = showDishMapper.selectDish(merchantId);
        return new ShowDishVO(categories, dishes);
    }
}
