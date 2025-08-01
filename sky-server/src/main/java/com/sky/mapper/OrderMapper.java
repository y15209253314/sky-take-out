package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.OrdersPageQueryDTO;
import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * @author Yee
 */
@Mapper
public interface OrderMapper {

    void insertOrder(Orders order);

    Page<Orders> getHistoryOrders(OrdersPageQueryDTO ordersPageQueryDTO);

    @Select("select * from orders where id = #{id}")
    Orders getById(Long id);

    void updateOrder(Orders orders);

    @Select("select count(id) from orders where status = #{status}")
    Integer countStatus(Integer status);
}
