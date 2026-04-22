package com.sun5hine.bieyun.service;

import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> list(CategoryListDTO categoryListDTO);

    void add(Category category);

    void update(Category category);

    void delete(Integer id);
}
