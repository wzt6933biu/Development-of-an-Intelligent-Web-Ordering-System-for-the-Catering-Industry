package com.sun5hine.bieyun.service.serviceImpl;

import com.sun5hine.bieyun.mapper.CategoryMapper;
import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;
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

    @Override
    public void add(Category category) throws Exception {
        Integer count = categoryMapper.countByName(category.getName());
        if (count > 0) {
            throw new Exception("分类名称已存在");
        }
        categoryMapper.add(category);
    }

    @Override
    public void update(Category category) throws Exception {
        Integer count = categoryMapper.countByName(category.getName());
        if (count > 0) {
            throw new Exception("分类名称已存在");
        }
        categoryMapper.update(category);
    }

    @Override
    public void delete(Integer id) {
        categoryMapper.delete(id);
    }
}
