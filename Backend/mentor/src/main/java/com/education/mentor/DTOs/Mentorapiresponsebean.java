package com.education.mentor.DTOs;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Mentorapiresponsebean<T> {
    private LocalDateTime localDateTime;
    private Boolean state;
    private String message;
    private T data;
    private String errorCode;

    public Mentorapiresponsebean(){};

    public Mentorapiresponsebean(LocalDateTime localDateTime, Boolean state, String message, T data, String errorCode) {
        this.localDateTime = localDateTime;
        this.state = state;
        this.message = message;
        this.data = data;
        this.errorCode = errorCode;
    }

    public Mentorapiresponsebean(LocalDateTime localDateTime, Boolean state, String message) {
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

    public static <T> Mentorapiresponsebean<T> success(T data, String message){
        return new Mentorapiresponsebean<T>(LocalDateTime.now(), true, message, data, null);
    }

    public static <T> Mentorapiresponsebean<T> success(String message){
        return new Mentorapiresponsebean<>(LocalDateTime.now(), true, message);
    }

    public static <T> Mentorapiresponsebean<T> error(String message, String errorcode){
        return new Mentorapiresponsebean<T>(LocalDateTime.now(), false, message, null, errorcode);
    }

    public static <T> Mentorapiresponsebean<T> error(String message){
        return new Mentorapiresponsebean<>(LocalDateTime.now(), false, message);
    }
    
}
