package com.sistema.controldental.security.domain.repository;

import com.sistema.controldental.security.domain.model.RefreshToken;

import java.util.Optional;
import java.util.UUID;

public interface IRefreshTokenRepositoryPort {
    RefreshToken save(RefreshToken refreshToken);
    Optional<RefreshToken> findByToken(String token);
    void deleteByToken(String token);
    void revokeAllByUserId(UUID userId);
    void deleteExpiredTokens();
}