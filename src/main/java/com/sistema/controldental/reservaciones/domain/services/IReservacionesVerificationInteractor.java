package com.sistema.controldental.reservaciones.domain.services;

import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;

public interface IReservacionesVerificationInteractor {
    void VerificarReservacion(Reservacion reservacion);
    void VerificarSecuenciaDeEstados(EstadoReservacion estado, EstadoReservacion siguienteEstado);
}
