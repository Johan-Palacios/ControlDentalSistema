package com.sistema.controldental.security.infraestructure.rest;

import com.sistema.controldental.security.infraestructure.rest.dtos.UserSession;
import com.sistema.controldental.security.infraestructure.rest.dtos.login.LoginRequest;
import com.sistema.controldental.security.infraestructure.rest.dtos.login.LoginResponse;
import com.sistema.controldental.security.infraestructure.rest.dtos.register.UserRegisterRequest;
import com.sistema.controldental.security.usecase.authenticator.IAuthenticationInteractor;
import com.sistema.controldental.shared.api.ApiResponse;
import com.sistema.controldental.shared.infraestructure.config.AppConfig;
import com.sistema.controldental.shared.infraestructure.config.AuthCookiesConstants;
import com.sistema.controldental.shared.infraestructure.config.JwtProperties;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Value;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
@RequestMapping(AppConfig.API_BASE_PATH + "/auth")
@AllArgsConstructor
class AuthController {
    private final IAuthenticationInteractor authenticationInteractor;
    private final AuthCookiesConstants authCookiesConstants;
    private final MessageSource messageSource;

    @PostMapping("/login")
    public ApiResponse<Void> login(@RequestBody @Valid LoginRequest loginRequestDTO, HttpServletResponse response, Locale locale) {
        final String token = authenticationInteractor.login(loginRequestDTO);
        addAuthCookie(response, token);
        String loginMessage = messageSource.getMessage("login.success", null, locale);
        return ApiResponse.success(null, loginMessage);
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(HttpServletResponse response) {
        final Cookie cookie = new Cookie(authCookiesConstants.getAccessTokenName(), StringUtils.EMPTY);
        cookie.setMaxAge(0);
        response.addCookie(cookie);
        return  ApiResponse.success(null, null);
    }

    @GetMapping("/me")
    public ApiResponse<UserSession> me(@CookieValue("access-token") String token) {
        UserSession user = authenticationInteractor.getUserSessionFromToken(token);
        return ApiResponse.success(user, "");
    }


    private void addAuthCookie(HttpServletResponse response, String token) {
        ResponseCookie cookie = ResponseCookie.from(authCookiesConstants.getAccessTokenName(), token)
                .httpOnly(authCookiesConstants.isHttpOnly())
                .secure(authCookiesConstants.isCookieSecure())
                .maxAge(authCookiesConstants.getCookieExpirationAccessToken())
                .sameSite(authCookiesConstants.getSameSite())
                .path("/")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
}
