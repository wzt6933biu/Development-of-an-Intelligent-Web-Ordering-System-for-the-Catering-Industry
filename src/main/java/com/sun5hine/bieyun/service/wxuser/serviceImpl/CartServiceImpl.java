package com.sun5hine.bieyun.service.wxuser.serviceImpl;

import com.sun5hine.bieyun.mapper.CartMapper;
import com.sun5hine.bieyun.pojo.entity.Cart;
import com.sun5hine.bieyun.pojo.vo.CartListVO;
import com.sun5hine.bieyun.service.wxuser.CartService;
import com.sun5hine.bieyun.utils.CurrentHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {
    @Autowired
    private CartMapper cartMapper;

    @Override
    public List<CartListVO> list() {
        Integer wxuserId = CurrentHolder.getCurrentId();
        return cartMapper.list(wxuserId);
    }

    @Override
    public void add(Cart cart) {
        cart.setWxuserId(CurrentHolder.getCurrentId());
        cartMapper.add(cart);
    }

    @Override
    public void delete(Integer id) {
        cartMapper.delete(id);
    }

    @Override
    public void update(Cart cart) {
        cartMapper.update(cart);
    }
}
