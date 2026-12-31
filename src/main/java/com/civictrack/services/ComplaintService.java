package com.civictrack.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.civictrack.dto.ComplaintRequest;

@Service
public class ComplaintService {
    private List<ComplaintRequest> cl = new ArrayList<>();
    private  int nextId = 1;

    public List<ComplaintRequest> getAllRequests() {
        return cl;
    }

    public void addComplaint(ComplaintRequest cr) {
        cr.setId(nextId);
        nextId++;
        cl.add(cr);
    }

    public ComplaintRequest getComplaintById(int id) {
        for (ComplaintRequest crs : cl) {
            if (crs.getId() == id) {
                return crs;
            }
        }
        return null;
    }
    public boolean deleteComplaint(int id){
        for(int i=0;i<cl.size();i++){
            if(cl.get(i).getId()==id){
                cl.remove(i);
                return true;
            }
        }
        return false;
    }

    public ComplaintRequest updateComplaint(int id,ComplaintRequest crr){
           
        for(int i=0;i<cl.size();i++){
            if(cl.get(i).getId()==id){
                    cl.get(i).setTitle(crr.getTitle());
                    cl.get(i).setDescription(crr.getDescription());
                    cl.get(i).setLocation(crr.getLocation());
                    return cl.get(i);
            }
        }
        return null;

    }

}
