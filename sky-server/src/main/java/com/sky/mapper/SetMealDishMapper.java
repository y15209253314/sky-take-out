package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Delete;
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

    @AutoFill(OperationType.INSERT)
    void insertBatch(List<SetmealDish> setMealDishes);

    @Delete("delete from setmeal_dish where setmeal_id = #{setmealId}")
    void deleteBySetmealId(Long setmealId);

    List<SetmealDish> getBySetmealId(Long id);
}
