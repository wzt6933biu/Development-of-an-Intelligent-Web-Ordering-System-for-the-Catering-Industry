package com.sun5hine.bieyun.service.merchant;

import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> list(CategoryListDTO categoryListDTO);

    void add(Category category) throws Exception;

    void update(Category category) throws Exception;

    void delete(Integer id) throws Exception;
}
