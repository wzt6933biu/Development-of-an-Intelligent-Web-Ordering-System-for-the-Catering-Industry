package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MerchantLoginMapper {
    User login();
}
