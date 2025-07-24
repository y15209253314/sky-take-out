package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.result.PageResult;

import java.util.List;

/**
 * @author Yee
 */

public interface DishService {

    void saveDishWithFlavor(DishDTO dishDTO);

    PageResult queryDishPage(DishPageQueryDTO dishPageQueryDTO);

    void deleteDish(List<Long> dishIds);
}

