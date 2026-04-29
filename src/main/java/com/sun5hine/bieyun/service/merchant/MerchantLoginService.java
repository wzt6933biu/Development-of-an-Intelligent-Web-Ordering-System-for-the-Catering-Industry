package com.sun5hine.bieyun.service.merchant;

import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.vo.LoginVO;

public interface MerchantLoginService {

    LoginVO login(LoginDTO loginDTO);

    void register(RegisDTO regisDTO);

    void update(User user);
}
