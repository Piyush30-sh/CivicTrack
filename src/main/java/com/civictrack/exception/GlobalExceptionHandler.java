package com.civictrack.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.civictrack.dto.ApiResponse;

import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;

@RestControllerAdvice
public class GlobalExceptionHandler {
   

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> ValidRequest(MethodArgumentNotValidException mx){
        ArrayList<String> ar=new ArrayList<>();
        
        for(var s:mx.getBindingResult().getFieldErrors()){
        ar.add(s.getField()+ " : "+s.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(new ApiResponse(ar,"Failed"));

    }



}
