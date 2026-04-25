package com.sun5hine.bieyun.mapper;

import com.github.pagehelper.Page;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Shops;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OverViewMapper {

    @Select("select count(*) from user where role = 1")
    Integer getMerchantNumber();

    @Select("select count(*) from user where role = 2")
    Integer getUserNumber();

    @Select("select count(*) from ordered")
    Integer getOrderNumber();

    @Select("select ifnull(sum(total), 0) from ordered")
    Double getTotalMoney();

    Page<Shops> getShopList(ListDTO listDTO);
}
