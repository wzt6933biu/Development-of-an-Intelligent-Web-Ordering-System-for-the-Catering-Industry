package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.entity.Cart;
import com.sun5hine.bieyun.pojo.vo.CartListVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CartMapper {
    List<CartListVO> list(Integer wxuserId);

    void add(Cart cart);

    @Delete("delete from cart where id = #{id}")
    void delete(Integer id);

    void update(Cart cart);

    @Select("SELECT d.id, d.name AS dishName, d.price, d.image FROM dish d WHERE d.id = #{dishId}")
    CartListVO getDishById(Integer dishId);
}
