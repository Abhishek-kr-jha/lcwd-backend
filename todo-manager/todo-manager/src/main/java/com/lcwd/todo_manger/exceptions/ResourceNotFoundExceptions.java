package com.lcwd.todo_manger.exceptions;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundExceptions extends  RuntimeException{
    private  String message;
    private HttpStatus status;

    public ResourceNotFoundExceptions(String message, HttpStatus status) {
        super(message);
        this.message = message;
        this.status = status;
    }
    public  ResourceNotFoundExceptions(){

    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }
}
