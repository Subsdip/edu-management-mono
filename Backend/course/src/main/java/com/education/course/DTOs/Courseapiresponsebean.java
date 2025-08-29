package com.education.course.DTOs;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Courseapiresponsebean<T> {
    private LocalDateTime localDateTime;
    private Boolean state;
    private String message;
    private T data;
    private String errorCode;

    public Courseapiresponsebean(){};

    public Courseapiresponsebean(LocalDateTime localDateTime, Boolean state, String message, T data, String errorCode) {
        this.localDateTime = localDateTime;
        this.state = state;
        this.message = message;
        this.data = data;
        this.errorCode = errorCode;
    }

    public Courseapiresponsebean(LocalDateTime localDateTime, Boolean state, String message) {
        this.localDateTime = localDateTime;
        this.state = state;
        this.message = message;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public Boolean getState() {
        return state;
    }

    public void setState(Boolean state) {
        this.state = state;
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

    public static <T> Courseapiresponsebean<T> success(T data, String message){
        return new Courseapiresponsebean<T>(LocalDateTime.now(), true, message, data, null);
    }

    public static <T> Courseapiresponsebean<T> success(String message){
        return new Courseapiresponsebean<>(LocalDateTime.now(), true, message);
    }

    public static <T> Courseapiresponsebean<T> error(String message, String errorcode){
        return new Courseapiresponsebean<T>(LocalDateTime.now(), false, message, null, errorcode);
    }

    public static <T> Courseapiresponsebean<T> error(String message){
        return new Courseapiresponsebean<>(LocalDateTime.now(), false, message);
    }
    
}
