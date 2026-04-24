package com.sun5hine.bieyun.ctrl.merchant;

import com.sun5hine.bieyun.pojo.dto.CategoryListDTO;
import com.sun5hine.bieyun.pojo.entity.Category;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.service.merchant.CategoryService;
import com.sun5hine.bieyun.utils.CurrentHolder;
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
        System.out.println(CurrentHolder.getCurrentId());
        categoryListDTO.setMerchantId(CurrentHolder.getCurrentId());
        return Result.success(categoryService.list(categoryListDTO));
    }

    @PostMapping("/add")
    public Result add(@RequestBody Category category) {
        log.info("商户添加商品分类");
        try {
            category.setMerchantId(CurrentHolder.getCurrentId());
            categoryService.add(category);
            return Result.success();
        } catch (Exception e) {
            log.error("添加分类失败", e);
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result update(@RequestBody Category category) {
        log.info("商户更改商品分类");
        try {
            categoryService.update(category);
            return Result.success();
        } catch (Exception e) {
            log.error("更新分类失败", e);
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/delete")
    public Result delete(@RequestParam Integer id) throws Exception {
        log.info("商户删除商品分类");
        try {
            categoryService.delete(id);
            return Result.success();
        }
        catch (Exception e) {
            log.error("删除分类失败", e);
            return Result.error(e.getMessage());
        }

    }
}