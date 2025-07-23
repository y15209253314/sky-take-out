package com.sky.controller.admin;


import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Yee
 */
@RestController
@RequestMapping("/admin/category")
@Api(tags = "菜品类别相关接口")
@Slf4j
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    @ApiOperation("菜品类别相关接口")
    public Result<String> save(@RequestBody CategoryDTO categoryDTO) {
        log.info("新增菜品类别：{}", categoryDTO);
        categoryService.save(categoryDTO);
        return Result.success();
    }

    @DeleteMapping
    @ApiOperation("删除菜品类别")
    public Result<String> delete(Long id) {
        log.info("删除菜品类别：{}", id);
        categoryService.deleteCategory(id);
        return Result.success();
    }

    @GetMapping("/page")
    @ApiOperation("分页查询菜品类别")
    public Result<PageResult> page(CategoryPageQueryDTO categoryPageQueryDTO) {
        log.info("分页查询菜品类别：{}", categoryPageQueryDTO);
        PageResult pageResult = categoryService.categoryPageQuery(categoryPageQueryDTO);
        return Result.success(pageResult);
    }

    @GetMapping("/list")
    @ApiOperation("根据类型查询菜品分类")
    public Result<List<Category>> list(Integer type){
        List<Category> list = categoryService.listByType(type);
        return Result.success(list);
    }

    @PostMapping("/status/{status}")
    @ApiOperation("启用禁用菜品类别")
    public Result<String> startOrStop(@PathVariable Integer status, Long id) {
        log.info("启用禁用菜品类别：{}", id);
        categoryService.startOrStop(status, id);
        return Result.success();
    }

    @PutMapping
    @ApiOperation("修改菜品类别信息")
    public Result<String> updateCategoryInfo(@RequestBody CategoryDTO categoryDTO) {
        log.info("修改菜品类别：{}", categoryDTO);
        categoryService.updateCategoryInfo(categoryDTO);
        return Result.success();
    }




}
