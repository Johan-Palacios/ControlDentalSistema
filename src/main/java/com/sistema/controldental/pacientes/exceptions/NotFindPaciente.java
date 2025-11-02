package com.sistema.controldental.pacientes.exceptions;

import com.sistema.controldental.shared.exception.InfraestructureException;

public class NotFindPaciente extends InfraestructureException {
    public NotFindPaciente(String name) {
        super("exception.paciente.notfind", name);
    }
}