package com.sky.handler;

import com.sky.constant.HttpStatusConstant;
import com.sky.exception.BaseException;
import com.sky.exception.NotLoginException;
import com.sky.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

/**
 * 全局异常处理器，处理项目中抛出的业务异常
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 捕获业务异常
     * @param ex
     * @return
     */
    @ExceptionHandler(value = BaseException.class)
    public Result<String> globalExceptionHandler(BaseException ex){
        log.error("异常信息：{}", ex.getMessage());
        return Result.error(HttpStatusConstant.OK, ex.getMessage());
    }

    @ExceptionHandler(value = NotLoginException.class)
    public Result<String> NotLoginExceptionHandler(NotLoginException ex){
        log.info("异常信息，{}", ex.getMessage());
        return Result.error(HttpStatusConstant.UNAUTHORIZED, ex.getMessage());
    }

    @ExceptionHandler(value = SQLIntegrityConstraintViolationException.class)
    public Result<String> SQLIntegrityConstraintViolationExceptionHandler(SQLIntegrityConstraintViolationException ex){
        log.info("异常信息,{}", ex.getMessage());
        return Result.error(HttpStatusConstant.ERROR, "新增员工失败");
    }
}
