package com.sun5hine.bieyun.service.admin.serviceImpl;

import com.sun5hine.bieyun.mapper.AdminLoginMapper;
import com.sun5hine.bieyun.pojo.dto.LoginDTO;
import com.sun5hine.bieyun.pojo.dto.RegisDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.vo.LoginVO;
import com.sun5hine.bieyun.service.admin.AdminLoginService;
import com.sun5hine.bieyun.utils.JwtUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@Service
public class AdminLoginServiceImpl implements AdminLoginService {

    @Autowired
    private AdminLoginMapper adminLoginMapper;

    @Override
    public LoginVO login(LoginDTO loginDTO) {
        // 1. 根据用户名查询商户
        User admin = adminLoginMapper.login(loginDTO);

        // 2. 校验用户是否存在
        if (admin == null) {
            throw new RuntimeException("账号不存在");
        }

        // 4. 校验密码
        if (!loginDTO.getPassword().equals(admin.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        // 3. 校验账号状态 (假设 1 为正常状态)
        if (admin.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用，请联系其他管理员");
        }

        if (admin.getRole() != 0) {
            throw new RuntimeException("权限错误");
        }

        // 5. 生成 Token
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", admin.getId());
        claims.put("phone", admin.getPhone());
        claims.put("username", admin.getUsername());
        String token = JwtUtils.generateJwt(claims);

        // 6. 封装返回结果
        LoginVO loginVO = new LoginVO();
        loginVO.setToken(token);
        loginVO.setId(admin.getId());
        loginVO.setUsername(admin.getUsername());

        return loginVO;
    }

    @Override
    public void register(RegisDTO regisDTO) {
        User user = new User();
        BeanUtils.copyProperties(regisDTO,user);
        user.setRole(0);
        user.setCreateTime(LocalDateTime.now());
        adminLoginMapper.register(user);
    }
}
