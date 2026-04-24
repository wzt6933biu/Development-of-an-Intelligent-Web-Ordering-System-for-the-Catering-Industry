package com.sun5hine.bieyun.service.admin.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.MerchantMapper;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.User;
import com.sun5hine.bieyun.pojo.vo.PageVO;
import com.sun5hine.bieyun.service.admin.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class MerchantServiceImpl implements MerchantService {
    @Autowired
    private MerchantMapper merchantMapper;

    @Override
    public PageVO<User> list(ListDTO listDTO) {
        PageHelper.startPage(listDTO.getPage(), listDTO.getPageSize());
        Page<User> page = (Page<User>) merchantMapper.list(listDTO);
        return new PageVO<>(page.getTotal(), page.getResult());
    }

    @Override
    public void update(User user) {
        merchantMapper.update(user);
    }

    @Override
    public void delete(Integer id) {
        merchantMapper.delete(id);
    }
}
