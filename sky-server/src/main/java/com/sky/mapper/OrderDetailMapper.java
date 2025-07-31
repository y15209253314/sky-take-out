package com.sky.mapper;

import com.sky.entity.OrderDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Yee
 */
@Mapper
public interface OrderDetailMapper {


    void insertBatch(List<OrderDetail> orderDetails);
}
