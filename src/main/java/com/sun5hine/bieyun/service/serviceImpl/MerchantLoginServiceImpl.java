package com.sun5hine.bieyun.service.serviceImpl;

import com.sun5hine.bieyun.mapper.MerchantLoginMapper;
import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.vo.LoginVO;
import com.sun5hine.bieyun.service.MerchantLoginService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sun5hine.bieyun.utils.JwtUtils;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class MerchantLoginServiceImpl implements MerchantLoginService {

    @Autowired
    private MerchantLoginMapper merchantLoginMapper;

    @Override
    public LoginVO login(LoginDTO loginDTO) {
        User user = merchantLoginMapper.login(loginDTO);
        if (user != null) {
            LoginVO loginVO = new LoginVO();
            loginVO.setUsername(user.getUsername());
            Map<String, Object> claims= Map.of("id",user.getId(),"phone",user.getPhone());
            loginVO.setToken(JwtUtils.generateJwt(claims));
            return loginVO;
        }
        return null;
    }

    @Override
    public void register(RegisDTO regisDTO) {
        User user = new User();
        BeanUtils.copyProperties(regisDTO,user);
        user.setStatus(1);
        user.setCreateTime(LocalDateTime.now());
        merchantLoginMapper.register(user);
    }
}
