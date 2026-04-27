package com.sun5hine.bieyun.mapper;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Wxuser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface UserMapper {

    List<Wxuser> list(ListDTO listDTO);

    @Update("update wxuser set status = #{status} where id = #{id}")
    void update(Wxuser wxuser);
}
