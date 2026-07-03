package com.example.project1.dto;


public class Response {

    private int statuscode;
    private String message;


    public Response(String message, int statuscode) {
        this.message = message;
        this.statuscode = statuscode;
    }


    public int getStatuscode() {
        return statuscode;
    }

    public void setStatuscode(int statuscode) {
        this.statuscode = statuscode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
