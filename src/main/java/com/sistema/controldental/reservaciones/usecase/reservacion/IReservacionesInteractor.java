package com.sistema.controldental.reservaciones.usecase.reservacion;

import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.ReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.create.CreateReservacion;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.edit.ReprogramateRequest;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.EstadoReservacionesResponseList;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.ReservacionResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface IReservacionesInteractor {
    Reservacion getReservacionById(String id);
    ReservacionResponse save(CreateReservacion createReservacion);
    Reservacion update(ReservacionEntity reservacion);
    ReservacionEntity getReferenceById(String id);
    Reservacion getReservacionByEstado(String estado);
    Reservacion setReservacionEstado(String estado);
    EstadoReservacionesResponseList getAllReservacionesList();
    Page<ReservacionResponse> getReservacionesPage(int page, int size, String estado, LocalDateTime fechaInicio, LocalDateTime fechaFin);
    Page<ReservacionResponse> getReservacionesPageByOdontologo(int page, int size, String estado, String username, LocalDateTime fechaInicio, LocalDateTime fechaFin);

    void updateAcceptReservation(String id, String username);
    void updateCancelReservation(String id, String username);

    Page<ReservacionResponse> getReservacionesPageByPaciente(int page, int size, String estado, String username, LocalDateTime fechaInicio, LocalDateTime fechaFin);

    ReservacionResponse getReservacionIdAndByPaciente(String username, String id);

    ReservacionResponse getReservacionAdminById(String id);

    void reprogramateReservationOfOdontologo(String id, @Valid ReprogramateRequest reprogramateRequest, String username);
}
