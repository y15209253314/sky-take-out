package com.sky.service;

import com.sky.dto.*;
import com.sky.result.PageResult;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;

/**
 * @author Yee
 */
public interface OrderService {
    OrderSubmitVO submitOrder(OrdersSubmitDTO ordersSubmitDTO);

    PageResult getHistoryOrders(int page, int pageSize, Integer status);

    OrderVO details(Long id);

    void userCancelOrderById(Long id) throws Exception;

    void repetition(Long id);

    PageResult conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO);

    OrderStatisticsVO orderStatistics();

    void confirmOrder(OrdersConfirmDTO ordersConfirmDTO);

    void rejectOrder(OrdersRejectionDTO ordersRejectionDTO) throws Exception;

    void cancelOrder(OrdersCancelDTO ordersCancelDTO) throws Exception;

    void deliveryOrder(Long id);

    void completeOrder(Long id);

    void paySuccess(String outTradeNo);

    void reminder(Long id);
}
