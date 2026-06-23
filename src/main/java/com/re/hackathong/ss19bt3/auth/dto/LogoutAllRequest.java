package com.re.hackathong.ss19bt3.auth.dto;

public class LogoutAllRequest {
    private String userId;

    public LogoutAllRequest() {}

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}

