package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.dto.WxLoginDTO;
import com.sun5hine.bieyun.pojo.entity.Wxuser;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface WxLoginMapper {

    @Select("select * from wxuser where openid = #{openid}")
    Wxuser login(String openid);

    @Insert("insert into wxuser(openid, username, avatar, status, create_time) values(#{openid}, #{username}, #{avatar}, 1, now())")
    void register(Wxuser wxuser);

    @Select("select * from wxuser where id = #{id}")
    Wxuser info();
}
