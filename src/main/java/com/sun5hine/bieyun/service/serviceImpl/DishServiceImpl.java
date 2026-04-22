package com.sun5hine.bieyun.service.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.DishMapper;
import com.sun5hine.bieyun.pojo.dto.DishListDTO;
import com.sun5hine.bieyun.pojo.entity.Dish;
import com.sun5hine.bieyun.pojo.vo.DishListVO;
import com.sun5hine.bieyun.pojo.result.PageResult;
import com.sun5hine.bieyun.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;

    @Override
    public PageResult<DishListVO> list(DishListDTO dishListDTO) {
        PageHelper.startPage(dishListDTO.getPage(), dishListDTO.getPageSize());
        Page<DishListVO> page = (Page<DishListVO>) dishMapper.list(dishListDTO);
        return new PageResult<>(page.getTotal(), page.getResult());
    }

    @Override
    public void add(Dish dish) throws Exception {
        Integer count = dishMapper.countByName(dish.getName());
        if (count > 0) {
            throw new Exception("商品名称已存在");
        }
        dish.setCreateTime(LocalDateTime.now());
        dishMapper.add(dish);
    }

    @Override
    public void update(Dish dish) {
        dishMapper.update(dish);
    }

    @Override
    public void delete(Integer id) {
        dishMapper.delete(id);
    }
}
