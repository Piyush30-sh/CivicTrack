package com.civictrack.dto;

import java.util.ArrayList;

public class ApiResponse {

    private String status;
    private Object message;

    public ApiResponse(Object msg, String statu) {
        SetMessage(msg);
        setStatus(statu);
    }

    public void SetMessage(Object st) {
        this.message = st;
    }

    public Object getMessage() {
        return message;
    }

    public void setStatus(String statu) {
        this.status = statu;

    }

    public String getStatus() {
        return status;
    }
}
