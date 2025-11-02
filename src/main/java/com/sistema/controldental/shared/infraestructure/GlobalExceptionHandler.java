package com.sistema.controldental.shared.infraestructure;

import com.sistema.controldental.odontologos.exceptions.DuplicatedNoColegiadoException;
import com.sistema.controldental.odontologos.exceptions.NotFindEspecialidadOdontologo;
import com.sistema.controldental.security.infraestructure.database.exceptions.NotFindUser;
import com.sistema.controldental.shared.api.ApiResponse;
import com.sistema.controldental.shared.exception.DomainException;
import com.sistema.controldental.shared.utils.MessageUtils;
import lombok.AllArgsConstructor;
import org.aspectj.bridge.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@AllArgsConstructor
public class GlobalExceptionHandler {

    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ApiResponse<Void>> handleDomain(DomainException ex) {
        logger.info(ex.getMessage());
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error("Error en el Servidor"));
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuthorizationDenied(AuthorizationDeniedException ex) {
        logger.info(ex.getMessage());
        String message = MessageUtils.getMessage("error.no_access");
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(message));
    }

    @ExceptionHandler(NotFindEspecialidadOdontologo.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFindEspecialidadOdontologo(NotFindEspecialidadOdontologo ex) {
        logger.info(ex.getMessage(), ex);
        String message = MessageUtils.getMessage("error.data.odontologo.especialidad.notfind");
        return ResponseEntity.badRequest()
                .body(ApiResponse.error(message));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrity(DataIntegrityViolationException ex) {
        logger.info(ex.getMessage(), ex);
        String message = MessageUtils.getMessage("error.data.integrity.violation");
        return ResponseEntity.badRequest()
                .body(ApiResponse.error(message));
    }

    @ExceptionHandler(NotFindUser.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFindUser(NotFindUser ex) {
        logger.info(ex.getMessage(), ex);
        String message = MessageUtils.getMessage("error.data.user.notfind");
        return ResponseEntity.badRequest()
                .body(ApiResponse.error(message));
    }

    @ExceptionHandler(DuplicatedNoColegiadoException.class)
    public ResponseEntity<ApiResponse<Void>> handleDuplicatedNoColegiado(DuplicatedNoColegiadoException ex) {
        logger.info(ex.getMessage(), ex);
        String message = MessageUtils.getMessage("error.data.odontologo.noColegiado.duplicated");
        return ResponseEntity.badRequest()
                .body(ApiResponse.error(message));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
        logger.info(ex.getMessage(), ex);
        String errorMessage = ex.getBindingResult()
                .getAllErrors()
                .get(0)
                .getDefaultMessage();
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(errorMessage));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Void>> handleRuntime(RuntimeException ex) {
        logger.info(ex.getMessage(), ex);
        return ResponseEntity
                .internalServerError()
                .body(ApiResponse.error("Error inesperado"));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleHttpNoReadableException(Exception ex) {
        logger.info(ex.getMessage(), ex);
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error("El cuerpo de la petición es inválido o está vacío."));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadCredentialsException(Exception ex) {
        logger.info(ex.getMessage(), ex);
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error("Credenciales de Ingreso Inválidas"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGenericException(Exception ex) {
        logger.error(ex.getMessage(), ex);
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error("Error inesperado"));
    }
}
