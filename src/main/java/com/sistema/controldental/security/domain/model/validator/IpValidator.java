package com.sistema.controldental.security.domain.model.validator;

import com.sistema.controldental.security.domain.model.annotation.ValidIp;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.net.InetAddress;

public class IpValidator implements ConstraintValidator<ValidIp, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true;
        }
        try {
            // noinspection ResultOfMethodCallIgnored
            InetAddress.getByName(value);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
