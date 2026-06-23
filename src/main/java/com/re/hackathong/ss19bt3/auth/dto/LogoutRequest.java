package com.re.hackathong.ss19bt3.auth.dto;

public class LogoutRequest {
    private String userId;
    private String deviceId;

    public LogoutRequest() {}

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
}

