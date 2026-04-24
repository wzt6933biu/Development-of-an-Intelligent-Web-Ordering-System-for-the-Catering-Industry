package com.sun5hine.bieyun.service.admin;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.vo.PageVO;

public interface UserService {
    PageVO<User> list(ListDTO listDTO);

    void update(User user);
}
