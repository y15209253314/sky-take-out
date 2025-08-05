package com.sky.service;

import com.sky.vo.TurnoverReportVO;

import java.time.LocalDate;

/**
 * @author Yee
 */
public interface ReportService {
    public TurnoverReportVO getTurnoverData(LocalDate begin, LocalDate end);
}
