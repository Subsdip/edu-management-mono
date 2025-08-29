package com.education.student.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.education.student.DTOs.Studentapiresponsebean;

@RestControllerAdvice
public class Globalexceptionhandler {
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Studentapiresponsebean<?>> runtimeError(RuntimeException ex){
        return new ResponseEntity<Studentapiresponsebean<?>>(Studentapiresponsebean.error(null, ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
