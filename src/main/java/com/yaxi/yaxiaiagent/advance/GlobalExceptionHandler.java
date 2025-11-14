package com.yaxi.yaxiaiagent.advance;

import com.yaxi.yaxiaiagent.exception.CommonException;
import com.yaxi.yaxiaiagent.util.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(CommonException.class)
    public Result<Object> handleCommonException(final CommonException e) {
        log.error("自定义异常 -> {}， 异常原因：{}", e.getClass().getName(), e.getMessage());
        return Result.error(500, e.getMessage());
    }
}