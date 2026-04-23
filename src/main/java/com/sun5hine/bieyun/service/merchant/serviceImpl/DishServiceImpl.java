package com.sun5hine.bieyun.service.merchant.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.DishMapper;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Dish;
import com.sun5hine.bieyun.pojo.vo.DishListVO;
import com.sun5hine.bieyun.pojo.vo.PageVO;
import com.sun5hine.bieyun.service.merchant.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;

    @Override
    public PageVO<DishListVO> list(ListDTO listDTO) {
        PageHelper.startPage(listDTO.getPage(), listDTO.getPageSize());
        Page<DishListVO> page = (Page<DishListVO>) dishMapper.list(listDTO);
        return new PageVO<>(page.getTotal(), page.getResult());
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
