package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

import java.util.List;

/**
 * @author Yee
 */

public interface DishService {

    void saveDishWithFlavor(DishDTO dishDTO);

    PageResult queryDishPage(DishPageQueryDTO dishPageQueryDTO);

    void deleteDish(List<Long> dishIds);

    DishVO getDishById(Long id);

    void updateDishInfo(DishDTO dishDTO);

    List<DishVO> listWithFlavor(Dish dish);

    void startOrStop(Integer status, Long id);
}

