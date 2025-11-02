package com.sistema.controldental.security.domain.model.annotation;

import com.sistema.controldental.security.domain.model.validator.IpValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = IpValidator.class)
@Target({ ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidIp {
    String message() default "{validation.ip}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}