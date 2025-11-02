package com.sistema.controldental.security.usecase.token;

import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.usecase.authenticator.AuthenticationInteractor;
import com.sistema.controldental.shared.infraestructure.config.JwtProperties;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class TokenInteractor implements ITokenInteractor{
    private static final Logger logger = LoggerFactory.getLogger(TokenInteractor.class);

    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;
    private final JwtProperties jwtProperties;

    @Override
    public String generateToken(Authentication authentication) {
        Instant now = Instant.now();
        String scope = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(" "));

        Instant expiresAt = now.plus(jwtProperties.getJwtExpiration(), ChronoUnit.MINUTES);
        User currentUser = (User) authentication.getPrincipal();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(currentUser.getEmail())
                .issuedAt(now)
                .expiresAt(now.plus(jwtProperties.getJwtExpiration(), ChronoUnit.MINUTES))
                .build();

        var jwtEncoderParameters = JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(), claims);
        return this.jwtEncoder.encode(jwtEncoderParameters).getTokenValue();
    }

    @Override
    public String getUserFromToken(String token) {
        try {
            Jwt jwtToken = jwtDecoder.decode(token);
            return jwtToken.getSubject();
        } catch (JwtException e) {
            logger.warn("Token inválido o expirado: {}", e.getMessage());
            throw new BadCredentialsException("Token inválido");
        }
    }

    @Override
    public boolean validateToken(String token) {
        try {
            jwtDecoder.decode(token);
            return true;
        } catch (Exception exception) {
            logger.error("[USER] : Error while trying to validate token", exception);
            throw new BadJwtException("Error while trying to validate token");
        }
    }
}
