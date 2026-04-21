package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface MerchantLoginMapper {
    @Select("select id,username,phone from user where phone=#{phone} and password=#{password}")
    User login(LoginDTO loginDTO);

    @Insert("insert into user(username,phone,password,status,create_time) values(#{username},#{phone},#{password},#{status},#{createTime})")
    void register(User user);
}
