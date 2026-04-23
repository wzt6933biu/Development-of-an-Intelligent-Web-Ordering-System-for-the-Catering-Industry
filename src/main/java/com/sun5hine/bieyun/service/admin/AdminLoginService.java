package com.sun5hine.bieyun.service.admin;

import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.vo.LoginVO;

public interface AdminLoginService {
    LoginVO login(LoginDTO loginDTO);

    void register(RegisDTO regisDTO);
}
