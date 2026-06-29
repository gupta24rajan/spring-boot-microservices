package com.lcom.user.service.execption;

import com.lcom.user.service.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExecptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse>handlerResourceNotFoundExecption(ResourceNotFoundException ex){
         String message=ex.getMessage();
       ApiResponse response=  ApiResponse.builder().message(message).status(HttpStatus.NOT_FOUND).build();

         return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
}
