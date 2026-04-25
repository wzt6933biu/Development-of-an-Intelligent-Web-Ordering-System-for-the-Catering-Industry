package com.sun5hine.bieyun.service.merchant.serviceImpl;

import com.sun5hine.bieyun.mapper.MerchantLoginMapper;
import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.vo.LoginVO;
import com.sun5hine.bieyun.service.merchant.MerchantLoginService;
import com.sun5hine.bieyun.utils.CurrentHolder;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sun5hine.bieyun.utils.JwtUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class MerchantLoginServiceImpl implements MerchantLoginService {

    @Autowired
    private MerchantLoginMapper merchantLoginMapper;

    @Override
    public LoginVO login(LoginDTO loginDTO) {
        // 1. 根据用户名查询商户
        User merchant = merchantLoginMapper.login(loginDTO);

        // 2. 校验用户是否存在
        if (merchant == null) {
            throw new RuntimeException("账号不存在");
        }

        // 4. 校验密码
        if (!loginDTO.getPassword().equals(merchant.getPassword())) {
            throw new RuntimeException("密码错误");
        }


        // 3. 校验账号状态 (假设 1 为正常状态)
        if (merchant.getStatus() == 0) {
            throw new RuntimeException("商店不允许开店，请联系管理员");
        }

        if (merchant.getRole() != 1) {
            throw new RuntimeException("权限错误");
        }


        // 5. 生成 Token
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", merchant.getId());
        claims.put("phone", merchant.getPhone());
        claims.put("username", merchant.getUsername());
        String token = JwtUtils.generateJwt(claims);

        // 6. 封装返回结果
        LoginVO loginVO = new LoginVO();
        loginVO.setToken(token);
        loginVO.setId(merchant.getId());
        loginVO.setAvatar(merchant.getAvatar());
        loginVO.setUsername(merchant.getUsername());

        return loginVO;
    }

    @Override
    public void register(RegisDTO regisDTO) {
        User user = new User();
        BeanUtils.copyProperties(regisDTO,user);
        user.setRole(1);
        user.setCreateTime(LocalDateTime.now());
        merchantLoginMapper.register(user);
    }

    @Override
    public void update(String avatar) {
        merchantLoginMapper.update(avatar, CurrentHolder.getCurrentId());
    }
}
