package com.pictet.client_service.ApiResponse;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@Getter
@Setter
public class ApiResponse<T> {
    private String message;
    private T data; 
    private String errorMessage;

    public ApiResponse(String m, T d){
        this.message = m;
        this.data = d;
    }

    public ApiResponse(String m, String e){
        this.message = m;
        this.errorMessage = e;
    }
}
