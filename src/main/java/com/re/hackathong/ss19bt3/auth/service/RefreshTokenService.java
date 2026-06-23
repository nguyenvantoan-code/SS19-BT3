package com.re.hackathong.ss19bt3.auth.service;

import com.re.hackathong.ss19bt3.auth.model.RefreshToken;
import com.re.hackathong.ss19bt3.auth.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    // expiry in minutes (configurable)
    private final Long refreshTokenDurationMinutes;

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository,
                               @Value("${app.refreshTokenDurationMinutes:43200}") Long refreshTokenDurationMinutes) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshTokenDurationMinutes = refreshTokenDurationMinutes;
    }

    /**
     * Create and persist a new RefreshToken for a given userId and deviceId.
     * deviceId should identify the device or session (UUID from client or server-generated).
     */
    public RefreshToken createRefreshToken(String userId, String deviceId) {
        String token = UUID.randomUUID().toString();
        Instant expiryDate = Instant.now().plus(refreshTokenDurationMinutes, ChronoUnit.MINUTES);
        RefreshToken refreshToken = new RefreshToken(token, userId, deviceId, expiryDate);
        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    /**
     * Revoke a single refresh token by token string.
     */
    @Transactional
    public void revokeByToken(String token) {
        refreshTokenRepository.findByToken(token).ifPresent(t -> refreshTokenRepository.delete(t));
    }

    /**
     * Revoke a refresh token for a specific device/session of the user.
     */
    @Transactional
    public void revokeByUserIdAndDeviceId(String userId, String deviceId) {
        refreshTokenRepository.deleteByUserIdAndDeviceId(userId, deviceId);
    }

    /**
     * Revoke all refresh tokens for a given user (logout from all devices).
     */
    @Transactional
    public void revokeAllForUser(String userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }

    /**
     * Cleanup expired tokens. This method can be invoked by a scheduled job (@Scheduled) or a maintenance job.
     * It deletes all tokens whose expiryDate is before now.
     */
    @Transactional
    public void cleanupExpiredTokens() {
        refreshTokenRepository.deleteByExpiryDateBefore(Instant.now());
    }
}

