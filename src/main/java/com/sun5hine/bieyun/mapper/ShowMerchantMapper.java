package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ShowMerchantMapper {

    @Select("select * from user where role = 1")
    List<User> list();
}
