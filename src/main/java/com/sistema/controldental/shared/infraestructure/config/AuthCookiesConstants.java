package com.sistema.controldental.shared.infraestructure.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class AuthCookiesConstants {
    @Value("${application.cookies.access-token.name}")
    private String accessTokenName;
    @Value("${application.cookies.refresh-token.name}")
    private String refreshTokenName;
    @Value("${application.cookies.http-only}")
    private boolean httpOnly;
    @Value("${application.cookies.secure}")
    private boolean cookieSecure;
    @Value("${application.security.jwt.expiration-cookie}")
    private long cookieExpirationAccessToken;
    @Value("${application.cookies.same-site}")
    private String sameSite;
}
