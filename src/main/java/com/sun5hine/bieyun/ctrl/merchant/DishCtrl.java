package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.DishListDTO;
import com.sun5hine.bieyun.pojo.entity.Dish;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/merchant/dish")
@Slf4j
public class DishCtrl {

    @Autowired
    private DishService dishService;

    @GetMapping("/list")
    public Result list(DishListDTO dishListDTO) {
        log.info("商户获取商品列表");
        return Result.success(dishService.list(dishListDTO));
    }

    @PostMapping("/add")
    public Result add(@RequestBody Dish dish) {
        log.info("商户添加商品");
        try {
            dishService.add(dish);
            return Result.success();
        } catch (Exception e) {
            log.error("添加商品失败", e);
            return Result.error(e.getMessage());
        }
    }
    @PostMapping("/update")
    public Result update(@RequestBody Dish dish) {
        log.info("商户更新商品");
        try {
            dishService.update(dish);
            return Result.success();
        } catch (Exception e) {
            log.error("更新商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/delete")
    public Result delete(@RequestParam Integer id) {
        log.info("商户删除商品");
        dishService.delete(id);
        return Result.success();
    }
}
