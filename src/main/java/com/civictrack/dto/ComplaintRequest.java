package com.civictrack.dto;
import jakarta.validation.constraints.NotBlank;;

public class ComplaintRequest {
    private int id=1;
    
    @NotBlank
     private String title;
     
     @NotBlank
     private String description;

     @NotBlank
     private String location;

  public ComplaintRequest(){
      
}
public void setId(int id){
    this.id=id;
}
public int getId(){
    return id;
}
    public void setTitle(String ti){
        this.title=ti;
    }
    public String getTitle(){
        return title;
    }
    public void setDescription(String des){
        this.description=des;
    }

    public String getDescription(){
        return description;
    }
    public void setLocation(String lo){
        this.location=lo;
    }
    public String getLocation(){
        return location;
    }
}
