package com.example.mspayment.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.example.mspayment.constant.ExceptionConstant.*;
import static org.springframework.http.HttpStatus.*;

@Slf4j
@RestControllerAdvice
public class ErrorHandle {

    @ExceptionHandler(Exception.class)
    @ResponseStatus( INTERNAL_SERVER_ERROR)
    public ExceptionResponse InternalException(Exception exception) {
        log.error("Exception occurred", exception);
        return new ExceptionResponse(UNEXPECTED_EXCEPTION_CODE, UNEXPECTED_EXCEPTION_MESSAGE );

    }


     @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse NotFoundException (NotFoundException exception) {
        log.error("Exception occurred", exception);
        return new ExceptionResponse(exception.getMessage(), exception.code);
    }
}
