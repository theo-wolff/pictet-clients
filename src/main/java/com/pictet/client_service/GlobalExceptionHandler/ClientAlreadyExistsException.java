package com.pictet.client_service.GlobalExceptionHandler;

public class ClientAlreadyExistsException extends Exception{
    
    public ClientAlreadyExistsException(String message){
        super(message);
    }
    
}