package com.re.hackathong.ss19bt3.auth.repository;

import com.re.hackathong.ss19bt3.auth.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    @Transactional
    void deleteByUserId(String userId);

    @Transactional
    void deleteByUserIdAndDeviceId(String userId, String deviceId);

    @Transactional
    void deleteByExpiryDateBefore(Instant now);
}

