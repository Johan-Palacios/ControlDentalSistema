package com.sistema.controldental.shared.exception;

import com.sistema.controldental.shared.utils.MessageUtils;

public class InfraestructureException extends RuntimeException {
    public InfraestructureException(String messageKey, Object... args) {
        super(MessageUtils.getMessage(messageKey, args));
    }
}