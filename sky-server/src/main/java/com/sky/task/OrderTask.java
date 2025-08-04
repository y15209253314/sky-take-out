package com.sky.task;

import com.sky.entity.Orders;
import com.sky.mapper.OrderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Yee
 */
@Component
@Slf4j
public class OrderTask {

    @Autowired
    private OrderMapper orderMapper;

    @Scheduled(cron = "0 * * * * ?")
    private void processTimeOutOrder(){
        log.info("处理超时订单");
        List<Orders> timeOutOrders = orderMapper.getOrderStatus(Orders.PENDING_PAYMENT, LocalDateTime.now().plusMinutes(-15));
        if (timeOutOrders != null && !timeOutOrders.isEmpty()){
            for (Orders order : timeOutOrders) {
                order.setStatus(Orders.CANCELLED);
                order.setCancelReason("支付超时");
                order.setCancelTime(LocalDateTime.now());
                orderMapper.updateOrder(order);
            }
        }
    }

    @Scheduled(cron = "0 0 1 * * ?")
    private void processDeliveryOrder(){
        log.info("处理派送订单");
        List<Orders> deliveryOrders = orderMapper.getOrderStatus(Orders.DELIVERY_IN_PROGRESS, LocalDateTime.now().plusMinutes(-60));
        if (deliveryOrders != null && !deliveryOrders.isEmpty()){
            for (Orders order : deliveryOrders) {
                order.setStatus(Orders.COMPLETED);
                orderMapper.updateOrder(order);
            }
        }
    }

}
