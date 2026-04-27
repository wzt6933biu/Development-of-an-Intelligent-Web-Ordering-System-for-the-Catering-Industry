package com.sun5hine.bieyun.service.admin.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.UserMapper;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Wxuser;
import com.sun5hine.bieyun.pojo.vo.PageVO;
import com.sun5hine.bieyun.service.admin.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public PageVO<Wxuser> list(ListDTO listDTO) {
        PageHelper.startPage(listDTO.getPage(), listDTO.getPageSize());
        Page<Wxuser> page = (Page<Wxuser>) userMapper.list(listDTO);
        return new PageVO<>(page.getTotal(), page.getResult());
    }

    @Override
    public void update(Wxuser wxuser) {
        userMapper.update(wxuser);
    }
}
