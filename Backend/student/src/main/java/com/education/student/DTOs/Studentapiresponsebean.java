package com.education.student.DTOs;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Studentapiresponsebean<T> {
    private LocalDateTime localDateTime;
    private Boolean status;
    private String message;
    private T data;
    private String errorCode;

    public Studentapiresponsebean(){};

    public Studentapiresponsebean(LocalDateTime localDateTime, Boolean status, String message, T data, String errorCode) {
        this.localDateTime = localDateTime;
        this.status = status;
        this.message = message;
        this.data = data;
        this.errorCode = errorCode;
    }

    public Studentapiresponsebean(LocalDateTime localDateTime, Boolean status, String message) {
        this.localDateTime = localDateTime;
        this.status = status;
        this.message = message;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public static <T> Studentapiresponsebean<T> success(T data, String message){
        return new Studentapiresponsebean<T>(LocalDateTime.now(), true, message, data, null);
    }

    public static <T> Studentapiresponsebean<T> success(String message){
        return new Studentapiresponsebean<>(LocalDateTime.now(), true, message);
    }

    public static <T> Studentapiresponsebean<T> error(String message, String errorcode){
        return new Studentapiresponsebean<T>(LocalDateTime.now(), false, message, null, errorcode);
    }

    public static <T> Studentapiresponsebean<T> error(String message){
        return new Studentapiresponsebean<>(LocalDateTime.now(), false, message);
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
    
}
