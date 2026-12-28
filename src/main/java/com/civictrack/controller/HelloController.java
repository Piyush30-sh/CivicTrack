package com.civictrack.controller;

import java.util.ArrayList;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.civictrack.dto.ApiResponse;
import com.civictrack.dto.ComplaintRequest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;



@RestController
public class HelloController {
    private static int nextId = 1;
       static  ArrayList<ComplaintRequest> cl=new ArrayList<>();
    @GetMapping("/api/hello")
    public ApiResponse sayhello() {
        return new ApiResponse("Welcome to CivicTrack!", "success");
    }

    @PostMapping("/api/complaints")
    public ResponseEntity<ApiResponse> complaints(@RequestBody ComplaintRequest cr) {
        if(cr.getTitle()==null  || cr.getDescription()==null||  cr.getLocation()==null ||cr.getDescription().isBlank() 
            || cr.getTitle().isBlank()   ||cr.getLocation().isBlank() ){
           return ResponseEntity.badRequest().body(new ApiResponse("Title, description and location are required", "Failed"));
        }
       cr.setId(nextId);
       nextId++;
        cl.add(cr);
   
      return ResponseEntity.created(null).body(new ApiResponse("Complaint received successfully", "success"));
    }
    @GetMapping("/api/complaints")
    public List<ComplaintRequest> complaintlList() {
        return cl;
    }
    
    
    

}
