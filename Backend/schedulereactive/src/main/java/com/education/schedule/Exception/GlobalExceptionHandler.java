package com.education.schedule.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.education.schedule.DTOs.Scheduleapiresponsebean;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Scheduleapiresponsebean<?>> runtimeError(RuntimeException ex){
        return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.error(null, ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
