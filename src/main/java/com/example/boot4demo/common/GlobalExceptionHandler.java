package com.example.boot4demo.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Result<Void>> handleBusinessExcption(
            BusinessException ex
    ){
//        log
        logger.warn("业务异常：code={},message={}",ex.getCode(),ex.getMessage());

//        处理 status 友好提示
        HttpStatus status = switch (ex.getCode()){
            case 404 -> HttpStatus.NOT_FOUND;
            case 409 -> HttpStatus.CONFLICT;
            default -> HttpStatus.BAD_REQUEST;
        };

//        返回 response
        return ResponseEntity.status(status)
                .body(Result.fail(ex.getCode(), ex.getMessage()));

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result<Map<String, String>>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex
    ){
//        log
//        logger.warn("参数异常：code={},message={}",ex.,ex.getMessage());
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        Map<String, String> errors = new LinkedHashMap<>();

        for(FieldError fieldError: fieldErrors){
//          收集字段和错误信息
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

//        返回 response
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Result.fail(400, "请求参数校验失败", errors));

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<Void>> handlerException(Exception ex){
        logger.error("系统异常",ex);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Result.fail(500,"系统繁忙，请稍后再试"));

    }

}
