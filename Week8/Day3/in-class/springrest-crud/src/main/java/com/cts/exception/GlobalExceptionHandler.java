package com.cts.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

/*
@RestControllerAdvice is a Spring stereotype annotation 
    that combines @ControllerAdvice and @ResponseBody
*/
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> resourceNotFound(ResourceNotFoundException e, WebRequest req) {
        ErrorDetail errDetails = new ErrorDetail(new Date(), e.getMessage(), req.getDescription(false));
        return new ResponseEntity<>(errDetails, HttpStatus.NOT_FOUND);
    }
}
