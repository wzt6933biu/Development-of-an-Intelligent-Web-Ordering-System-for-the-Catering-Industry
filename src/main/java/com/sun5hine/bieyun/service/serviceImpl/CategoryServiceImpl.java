package com.sun5hine.bieyun.service.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.CategoryMapper;
import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;
import com.sun5hine.bieyun.pojo.result.PageResult;
import com.sun5hine.bieyun.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<Category> list(CategoryListDTO categoryListDTO) {
        return categoryMapper.list(categoryListDTO);
    }
}
