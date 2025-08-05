package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.GoodsSalesDTO;
import com.sky.dto.OrdersPageQueryDTO;
import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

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

    @Select("select * from orders where status = #{status} and order_time < #{orderTime}")
    List<Orders> getOrderStatus(Integer  status, LocalDateTime orderTime);

    @Select("select * from orders where out_trade_no = #{outTradeNo} and user_id = #{currentId}")
    Orders getByOutTradeNo(String outTradeNo, Long currentId);

    Double getTurnoverData(Map<String, Object> map);

    Integer countOrderData(Map<String, Object> map);

    List<GoodsSalesDTO> getTop10(LocalDateTime begin, LocalDateTime end);
}
