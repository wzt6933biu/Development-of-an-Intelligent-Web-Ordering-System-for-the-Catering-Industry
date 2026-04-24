package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface CategoryMapper {

    List<Category> list(CategoryListDTO categoryListDTO);

    @Select("select count(*) from category where name = #{name}")
    Integer countByName(String name);

    @Insert("insert into category(merchant_id, name) values(#{merchantId},#{name})")
    void add(Category category);

    @Update("update category set name=#{name} where id=#{id}")
    void update(Category category);

    @Delete("delete from category where id=#{id}")
    void delete(Integer id);

    @Select("select count(*) from dish where category_id = #{categoryId}")
    Integer countByCategoryId(Integer categoryId);
}
