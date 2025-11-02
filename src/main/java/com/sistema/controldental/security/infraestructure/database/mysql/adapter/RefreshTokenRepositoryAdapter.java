package com.sistema.controldental.security.infraestructure.database.mysql.adapter;

import com.sistema.controldental.security.domain.model.RefreshToken;
import com.sistema.controldental.security.domain.repository.IRefreshTokenRepositoryPort;
import com.sistema.controldental.security.infraestructure.database.mysql.repository.IRefreshTokenJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class RefreshTokenRepositoryAdapter implements IRefreshTokenRepositoryPort {
    private final IRefreshTokenJpaRepository refreshTokenJpaRepository;

    @Override
    public RefreshToken save(RefreshToken refreshToken) {
        return null;
    }

    @Override
    public Optional<RefreshToken> findByToken(String token) {
        return Optional.empty();
    }

    @Override
    public void deleteByToken(String token) {

    }

    @Override
    public void revokeAllByUserId(UUID userId) {

    }

    @Override
    public void deleteExpiredTokens() {

    }
}