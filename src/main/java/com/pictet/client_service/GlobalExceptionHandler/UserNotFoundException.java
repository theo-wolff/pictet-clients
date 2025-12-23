package com.pictet.client_service.GlobalExceptionHandler;

public class UserNotFoundException extends Exception{
    
    public UserNotFoundException(String message){
        super(message);
    }
}
