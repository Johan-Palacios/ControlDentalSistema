package com.sistema.controldental.shared.utils.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.springframework.context.MessageSource;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = SecurePasswordValidator.class)
@Target({ ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface SecurePassword {
    String message() default "{password.validation.error}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
