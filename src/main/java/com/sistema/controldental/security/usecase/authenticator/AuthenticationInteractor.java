package com.sistema.controldental.security.usecase.authenticator;

import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.rest.dtos.UserSession;
import com.sistema.controldental.security.infraestructure.rest.dtos.login.LoginRequest;
import com.sistema.controldental.security.infraestructure.rest.dtos.register.UserRegisterRequest;
import com.sistema.controldental.security.usecase.exceptions.UnAuthorizedException;
import com.sistema.controldental.security.usecase.mapper.AuthMapper;
import com.sistema.controldental.security.usecase.mapper.UserSessionMapper;
import com.sistema.controldental.security.usecase.token.ITokenInteractor;
import com.sistema.controldental.security.usecase.users.IUserInteractor;
import lombok.AllArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.ProviderNotFoundException;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.BadJwtException;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;

import javax.management.relation.RoleNotFoundException;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class AuthenticationInteractor implements IAuthenticationInteractor, UserDetailsService {
    private static final Logger logger = LoggerFactory.getLogger(AuthenticationInteractor.class);

    private final ITokenInteractor tokenService;
    private final PasswordEncoder passwordEncoder;
    private final IUserInteractor userService;
    private final AuthenticationConfiguration authenticationConfiguration;

    @Override
    public String login(final LoginRequest loginRequestDTO) {
        try {
            final AuthenticationManager authenticationManager = authenticationConfiguration.getAuthenticationManager();
            final Authentication authRequest = AuthMapper.fromDto(loginRequestDTO);
            final Authentication authentication = authenticationManager.authenticate(authRequest);
            return tokenService.generateToken(authentication);

        } catch (BadCredentialsException e) {
            logger.info("Bad credentials");
            throw new BadCredentialsException("Bad credentials");
        }
        catch (Exception e) {
            logger.error("[USER] : Error mientras se inicia sesión", e);
            throw new ProviderNotFoundException("Error mientras se inicia sesión");
        }
    }

    @Override
    public boolean validateToken(String token) {
        return tokenService.validateToken(token);
    }

    @Override
    public String getUserFromToken(String token) {
        logger.info("[USER] : Validando el token de usuario {}", token);
        return tokenService.getUserFromToken(token);
    }

    @Override
    public UserSession getUserSessionFromToken(String token) {
        String email = getUserFromToken(token);

        Optional<User> user = userService.findByEmail(email);
        if (user.isEmpty()) {
            throw new UsernameNotFoundException("User not found");
        }
        return UserSessionMapper.userToUserSession(user.get());
    }

    @Override
    public void createUser(final UserRegisterRequest createUserDto) {
        final User createUser = AuthMapper.fromDto(createUserDto);
        createUser.setHashPassword(passwordEncoder.encode(createUserDto.password()));
        final User user = userService
                .saveUser(createUser, createUserDto.estado(), createUserDto.rol());
        logger.info("[USER] : User successfully created with id {}", user.getId());
    }

    @Override
    public User getUser(UUID id) {
        return userService.findById(id)
                .orElseThrow(() -> {
                    logger.error("[USER] : User not found with id {}", id);
                    return new NoSuchElementException("Usuario no encontrado");
                });
    }

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {
        return userService.findByEmail(username)
                .orElseThrow(() -> {
                    logger.error("[USER] : User not found with email {}", username);
                    return new UsernameNotFoundException("User not found");
                });
    }
}