package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author Yee
 */
@Mapper
public interface SetMealDishMapper {

    @Select("select dish_id from setmeal_dish")
    List<Long> getSetMeal();


    List<Long> getSetMealByDishId(List<Long> dishIds);
}
