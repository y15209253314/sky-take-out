package com.sky.aspect;

import com.sky.annotation.AutoFill;
import com.sky.constant.AutoFillConstant;
import com.sky.context.BaseContext;
import com.sky.enumeration.OperationType;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.apache.ibatis.ognl.OgnlRuntime.setFieldValue;

/**
 * @author Yee
 */
@Aspect
@Component
@Slf4j
public class AutoFillAspect {

    @Pointcut("execution(* com.sky.mapper.*.*(..)) && @annotation(com.sky.annotation.AutoFill)")
    public void autoFillPointCut() {

    }

    @Before("autoFillPointCut()")
    public void autoFill(JoinPoint joinPoint) {
        log.info("开始进行数据填充");
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        OperationType operationTypeValue = signature.getMethod().getAnnotation(AutoFill.class).value();

        Object[] object = joinPoint.getArgs();
        if (object == null || object.length == 0) {
            return;
        }
        Object entity = object[0];
        LocalDateTime currentOperationTime = LocalDateTime.now();
        Long currentOperationId = BaseContext.getCurrentId();
        try {
            if (operationTypeValue == OperationType.INSERT) {
                invokeMethod(entity, AutoFillConstant.SET_CREATE_TIME, LocalDateTime.class, currentOperationTime);
                invokeMethod(entity, AutoFillConstant.SET_CREATE_USER, Long.class, currentOperationId);
                invokeMethod(entity, AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class, currentOperationTime);
                invokeMethod(entity, AutoFillConstant.SET_UPDATE_USER, Long.class, currentOperationId);
            } else if (operationTypeValue == OperationType.UPDATE) {
                invokeMethod(entity, AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class, currentOperationTime);
                invokeMethod(entity, AutoFillConstant.SET_UPDATE_USER, Long.class, currentOperationId);
            }
        } catch (Exception e) {
            log.error("自动填充字段时发生异常，实体类：{}", entity.getClass().getSimpleName(), e);
        }
    }

    /**
     * 通用反射调用方法
     */
    private void invokeMethod(Object target, String methodName, Class<?> paramType, Object value) throws Exception {
        Method method = target.getClass().getDeclaredMethod(methodName, paramType);
        method.setAccessible(true); // 允许访问private方法
        method.invoke(target, value);
    }
}
