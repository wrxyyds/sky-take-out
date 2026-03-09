package com.sky.aspect;

import com.sky.annotation.AutoFill;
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

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

@Aspect
@Component
@Slf4j
public class AutoFillAspect {
    // 先定义切点 切点是
    @Pointcut("execution(* com.sky.mapper.*.*(..)) && @annotation(com.sky.annotation.AutoFill)")
    public void autoFillPointcut() {
    }

    @Before("autoFillPointcut()")
    public void autoFillTimeAndOperator(JoinPoint joinPoint) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        log.info("开始进行时间和操作人字段的自动填充");
        //获取阐述列表上的对象
        Object[] args = joinPoint.getArgs();
        if(args == null || args.length == 0){
            return;
        }
        Object entity = args[0];
        //获取操作类型是更新操作还是插入操作
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        AutoFill autoFill = method.getAnnotation(AutoFill.class);

        if(autoFill.operationType() == OperationType.INSERT){
            Method setCreateTimeMethod = entity.getClass().getMethod("setCreateTime", LocalDateTime.class);
            Method setUpdateTimeMethod = entity.getClass().getMethod("setUpdateTime", LocalDateTime.class);
            Method setCreateUserMethod = entity.getClass().getMethod("setCreateUser", Long.class);
            Method setUpdateUserMethod = entity.getClass().getMethod("setUpdateUser", Long.class);

            Long operatorId = BaseContext.getCurrentId();
            LocalDateTime now = LocalDateTime.now();

            setCreateTimeMethod.invoke(entity, now);
            setUpdateTimeMethod.invoke(entity, now);
            setCreateUserMethod.invoke(entity, operatorId);
            setUpdateUserMethod.invoke(entity, operatorId);
        }
        else{
            Method setUpdateTimeMethod = entity.getClass().getMethod("setUpdateTime", LocalDateTime.class);
            Method setUpdateUserMethod = entity.getClass().getMethod("setUpdateUser", Long.class);

            Long operatorId = BaseContext.getCurrentId();
            LocalDateTime now = LocalDateTime.now();

            setUpdateTimeMethod.invoke(entity, now);
            setUpdateUserMethod.invoke(entity, operatorId);
        }

    }
}
