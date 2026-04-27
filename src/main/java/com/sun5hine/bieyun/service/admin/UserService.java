package com.sun5hine.bieyun.service.admin;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Wxuser;
import com.sun5hine.bieyun.pojo.vo.PageVO;

public interface UserService {
    PageVO<Wxuser> list(ListDTO listDTO);

    void update(Wxuser wxuser);
}
