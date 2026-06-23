package com.re.hackathong.ss19bt3.auth.controller;

import com.re.hackathong.ss19bt3.auth.dto.LogoutAllRequest;
import com.re.hackathong.ss19bt3.auth.dto.LogoutRequest;
import com.re.hackathong.ss19bt3.auth.service.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RefreshTokenService refreshTokenService;

    public AuthController(RefreshTokenService refreshTokenService) {
        this.refreshTokenService = refreshTokenService;
    }

    /**
     * Logout from current device/session. Expects userId and deviceId.
     * The client should supply deviceId when logging in and when logging out.
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody LogoutRequest request) {
        if (request.getUserId() == null || request.getDeviceId() == null) {
            return ResponseEntity.badRequest().body("userId and deviceId are required");
        }
        refreshTokenService.revokeByUserIdAndDeviceId(request.getUserId(), request.getDeviceId());
        return ResponseEntity.ok().body("Logged out from device");
    }

    /**
     * Logout from all devices for the given userId.
     */
    @PostMapping("/logoutAllDevices")
    public ResponseEntity<?> logoutAllDevices(@RequestBody LogoutAllRequest request) {
        if (request.getUserId() == null) {
            return ResponseEntity.badRequest().body("userId is required");
        }
        refreshTokenService.revokeAllForUser(request.getUserId());
        return ResponseEntity.ok().body("Logged out from all devices");
    }
}

