package com.sun5hine.bieyun.ctrl.wxuser;

import com.sun5hine.bieyun.pojo.entity.Cart;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.wxuser.CartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/wxuser/cart")
@Slf4j
public class CartCtrl {
    @Autowired
    private CartService cartService;

    @GetMapping("/list")
    public Result list() {
        log.info("展示购物车");
        return Result.success(cartService.list());
    }

    @PostMapping("/add")
    public Result add(@RequestBody  Cart cart) {
        log.info("添加购物车");
        cartService.add(cart);
        return Result.success();
    }

    @DeleteMapping("/delete")
    public Result delete(@RequestParam Integer id) {
        log.info("删除购物车");
        cartService.delete(id);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Cart cart) {
        log.info("更新购物车");
        cartService.update(cart);
        return Result.success();
    }

    @DeleteMapping("/clear")
    public Result clear() {
        log.info("清空购物车");
        cartService.list().forEach(cart -> cartService.delete(cart.getId()));
        return Result.success();
    }

}
