package com.sun5hine.bieyun.service.wxuser.serviceImpl;

import com.sun5hine.bieyun.mapper.ShowMerchantMapper;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.service.wxuser.ShowMerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowMerchantServiceImpl implements ShowMerchantService {
    @Autowired
    private ShowMerchantMapper showMerchantMapper;

    @Override
    public List<User> list() {
        return showMerchantMapper.list();
    }
}
