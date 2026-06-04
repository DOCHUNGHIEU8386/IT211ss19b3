package com.example.it211ss19b3.service;

import com.example.it211ss19b3.entity.RefreshToken;
import com.example.it211ss19b3.repository.RefreshTokenRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshTokenService(
            RefreshTokenRepository repository) {
        this.repository = repository;
    }

    public RefreshToken createRefreshToken(
            Long userId,
            String deviceId
    ) {

        RefreshToken token =
                new RefreshToken();

        token.setUserId(userId);

        token.setDeviceId(
                deviceId != null
                        ? deviceId
                        : UUID.randomUUID().toString()
        );

        token.setToken(
                UUID.randomUUID().toString()
        );

        token.setExpiryDate(
                Instant.now()
                        .plus(7, ChronoUnit.DAYS)
        );

        return repository.save(token);
    }

    @Transactional
    public void logoutCurrentDevice(
            Long userId,
            String deviceId
    ) {

        repository.deleteByUserIdAndDeviceId(
                userId,
                deviceId
        );
    }

    @Transactional
    public void logoutAllDevices(
            Long userId
    ) {

        repository.deleteByUserId(userId);
    }

    public void cleanupExpiredTokens() {

        repository.deleteByExpiryDateBefore(
                Instant.now()
        );
    }
}