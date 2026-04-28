package com.sun5hine.bieyun.service.wxuser;

import com.sun5hine.bieyun.pojo.entity.Cart;
import com.sun5hine.bieyun.pojo.vo.CartListVO;

import java.util.List;

public interface CartService {
    List<CartListVO> list();

    void add(Cart cart);

    void delete(Integer id);

    void update(Cart cart);
}
