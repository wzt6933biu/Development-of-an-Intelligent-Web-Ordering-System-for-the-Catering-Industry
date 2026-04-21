package com.sun5hine.bieyun.service;

import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;
import com.sun5hine.bieyun.pojo.result.PageResult;

import java.util.List;

public interface CategoryService {
    List<Category> list(CategoryListDTO categoryListDTO);
}
