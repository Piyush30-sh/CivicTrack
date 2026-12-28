package com.civictrack.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.civictrack.dto.ApiResponse;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public ApiResponse sayhello() {
        return new ApiResponse("Welcome to CivicTrack!", "success");
    }

}
