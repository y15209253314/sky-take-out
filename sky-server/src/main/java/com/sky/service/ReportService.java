package com.sky.service;

import com.sky.vo.OrderReportVO;
import com.sky.vo.SalesTop10ReportVO;
import com.sky.vo.TurnoverReportVO;
import com.sky.vo.UserReportVO;

import java.time.LocalDate;

/**
 * @author Yee
 */
public interface ReportService {
    TurnoverReportVO getTurnoverData(LocalDate begin, LocalDate end);

    UserReportVO getUserData(LocalDate begin, LocalDate end);

    OrderReportVO getOrderData(LocalDate begin, LocalDate end);

    SalesTop10ReportVO getSalesTop10(LocalDate begin, LocalDate end);
}
