package com.nithesh.campusconnect.dto;

public class LoginRequest {
    private String email;
    private String password;
    public LoginRequest(){}
    public void setEmail(String email){
        this.email=email;
    }
    public String getEmail(){
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
