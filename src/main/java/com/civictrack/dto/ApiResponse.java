package com.civictrack.dto;


public class ApiResponse {
    private String message;
    private  String status;
    public ApiResponse(String msg,String statu){
      setMessage(msg);
      setStatus(statu);
    }
    public void setMessage(String msg){
          this.message=msg;
    }
    public String getMessage(){
        return message;
    }
    public void setStatus(String statu){
          this.status=statu;

    }
    public String getStatus(){
        return status;
    }
}
