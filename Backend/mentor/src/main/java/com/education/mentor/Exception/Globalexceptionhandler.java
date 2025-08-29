package com.education.mentor.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.education.mentor.DTOs.Mentorapiresponsebean;

@RestControllerAdvice
public class Globalexceptionhandler {
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Mentorapiresponsebean<?>> runtimeError(RuntimeException ex){
        return new ResponseEntity<Mentorapiresponsebean<?>>(Mentorapiresponsebean.error(null, ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
