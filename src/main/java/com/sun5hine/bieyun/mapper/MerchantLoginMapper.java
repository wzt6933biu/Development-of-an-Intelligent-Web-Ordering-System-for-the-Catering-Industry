package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface MerchantLoginMapper {

    @Select("select * from user where phone=#{phone} and role=1")
    User login(LoginDTO loginDTO);

    @Insert("insert into user(username,phone,password,role,create_time) values(#{username},#{phone},#{password},#{role},#{createTime})")
    void register(User user);

    @Update("update user set avatar=#{avatar} where id=#{id}")
    void update(String avatar, Integer id);
}
