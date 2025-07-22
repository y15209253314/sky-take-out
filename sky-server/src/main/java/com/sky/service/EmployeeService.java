package com.sky.service;

import com.sky.dto.EmployeeLoginDTO;
import com.sky.entity.Employee;

/**
 * @author Yee
 */
public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO 员工账号登录信息
     * @return 员工信息
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

}
