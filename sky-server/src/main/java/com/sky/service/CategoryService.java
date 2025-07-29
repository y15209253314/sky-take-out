package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;

import java.util.List;

/**
 * @author Yee
 */
public interface CategoryService {
    void save(CategoryDTO categoryDTO);

    void deleteCategory(Long id);

    PageResult categoryPageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    List<Category> listByType(Integer type);

    void startOrStop(Integer status, Long id);

    void updateCategoryInfo(CategoryDTO categoryDTO);

}
