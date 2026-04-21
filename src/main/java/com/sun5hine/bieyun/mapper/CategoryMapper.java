package com.sun5hine.bieyun.mapper;

import com.github.pagehelper.Page;
import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {

    List<Category> list(CategoryListDTO categoryListDTO);
}
