package com.education.course.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.education.course.DTOs.Courseapiresponsebean;

@RestControllerAdvice
public class Globalexceptionhandler {
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Courseapiresponsebean<?>> runtimeError(RuntimeException ex){
        return new ResponseEntity<Courseapiresponsebean<?>>(Courseapiresponsebean.error(null, ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
