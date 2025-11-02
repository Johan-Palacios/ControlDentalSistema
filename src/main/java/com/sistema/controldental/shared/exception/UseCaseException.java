package com.sistema.controldental.shared.exception;

import com.sistema.controldental.shared.utils.MessageUtils;

public class UseCaseException extends RuntimeException {
    public UseCaseException(String messageKey, Object... args) {
        super(MessageUtils.getMessage(messageKey, args));
    }
}