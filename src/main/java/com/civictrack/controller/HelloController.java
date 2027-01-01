package com.civictrack.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.civictrack.dto.ApiResponse;
import com.civictrack.dto.ComplaintRequest;
import com.civictrack.services.ComplaintService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class HelloController {
    private final ComplaintService cs;
    
    public HelloController(ComplaintService css) {
        this.cs = css;
    }

    @GetMapping("/api/hello")
    public ApiResponse sayhello() {
        return new ApiResponse("Welcome to CivicTrack!", "success");
    }

    @PostMapping("/api/complaints")
    public ResponseEntity<ApiResponse> complaints(@Valid @RequestBody ComplaintRequest cr) {


        cs.addComplaint(cr);
        return ResponseEntity.created(null).body(new ApiResponse("Complaint received successfully", "success"));
    }

    @GetMapping("/api/complaints")
    public List<ComplaintRequest> complaintlList() {
        return cs.getAllRequests();
    }

    @GetMapping("/api/complaints/{id}")
    public ResponseEntity<ComplaintRequest> findid(@PathVariable int id) {
        ComplaintRequest cr = cs.getComplaintById(id);
        if (cr == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(cr);
    }

    @DeleteMapping("/api/complaints/{id}")
    public ResponseEntity<ApiResponse> delcustomer(@PathVariable int id) {

        if (cs.deleteComplaint(id)) {
            return ResponseEntity.ok()
                    .body(new ApiResponse("Complaint With id :" + id + " Remove Successfully !", "Success"));

        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/api/complaints/{id}")
    public ResponseEntity<ComplaintRequest> updateComplaint(@Valid @PathVariable int id,
            @RequestBody ComplaintRequest crr) {

        ComplaintRequest cr = cs.updateComplaint(id, crr);
        if (cr != null) {
            return ResponseEntity.ok().body(cr);
        }
   

        
        return ResponseEntity.notFound().build();
    }

}
   