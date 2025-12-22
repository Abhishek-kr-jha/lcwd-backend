package com.lcwd.todo_manger.exceptions;


import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // we have create handler methods for specific exceptions
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String>handlerNullPointerExceptions(NullPointerException ex){
        logger.info("Its null ponter exception from global handler");
        return  new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

    }
    //handling Resource not found exceptions
    @ExceptionHandler(ResourceNotFoundExceptions.class)
    public ResponseEntity<ExceptionsResponse>handlerResourceNotFoundException(ResourceNotFoundExceptions ex){
        logger.info("ERROR : {}",ex.getMessage());
        ExceptionsResponse response = new ExceptionsResponse();
        response.setMessage(ex.getMessage());
        response.setHttpStatus(HttpStatus.NOT_FOUND);
        response.setSuccess(false);
        return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

    }
}
