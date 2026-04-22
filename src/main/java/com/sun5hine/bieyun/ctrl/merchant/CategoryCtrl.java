package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/merchant/category")
@Slf4j
public class CategoryCtrl {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public Result list(CategoryListDTO categoryListDTO) {
        log.info("商户获取商品分类列表");
        return Result.success(categoryService.list(categoryListDTO));
    }

    @PostMapping("/add")
    public Result add(@RequestBody Category category) {
        log.info("商户添加商品分类");
        categoryService.add(category);
        return Result.success();
    }

    @PostMapping("/update")
    public Result update(@RequestBody Category category) {
        log.info("商户更改商品分类");
        categoryService.update(category);
        return Result.success();
    }

    @DeleteMapping("/delete")
    public Result delete(@RequestParam Integer id) {
        log.info("商户删除商品分类");
        categoryService.delete(id);
        return Result.success();
    }
}