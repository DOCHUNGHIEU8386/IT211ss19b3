package com.example.it211ss19b3.controller;

import com.example.it211ss19b3.dto.LogoutRequest;
import com.example.it211ss19b3.service.RefreshTokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RefreshTokenService service;

    public AuthController(
            RefreshTokenService service) {
        this.service = service;
    }

    @PostMapping("/logout")
    public String logout(
            @RequestBody LogoutRequest request
    ) {

        service.logoutCurrentDevice(
                request.getUserId(),
                request.getDeviceId()
        );

        return "Current device logged out";
    }

    @PostMapping("/logoutAllDevices")
    public String logoutAllDevices(
            @RequestBody LogoutRequest request
    ) {

        service.logoutAllDevices(
                request.getUserId()
        );

        return "All devices logged out";
    }
}