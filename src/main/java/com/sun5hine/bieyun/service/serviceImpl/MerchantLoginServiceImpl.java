package com.sun5hine.bieyun.service.serviceImpl;

import com.sun5hine.bieyun.mapper.MerchantLoginMapper;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.service.MerchantLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sun5hine.bieyun.utils.JwtUtils;

import java.util.Map;

@Service
public class MerchantLoginServiceImpl implements MerchantLoginService {

    @Autowired
    private MerchantLoginMapper merchantLoginMapper;

    @Override
    public String login() {
        User user = merchantLoginMapper.login();
        if (user != null) {
            Map<String, Object> claims= Map.of("id",user.getId(),"phone",user.getPhone());
            return JwtUtils.generateJwt(claims);
        }
        return "";
    }
}
