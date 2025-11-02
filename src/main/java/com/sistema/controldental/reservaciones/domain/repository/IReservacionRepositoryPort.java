package com.sistema.controldental.reservaciones.domain.repository;

import aj.org.objectweb.asm.commons.Remapper;
import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.ReservacionEntity;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface IReservacionRepositoryPort {
    Reservacion getReservacionById(String id);
    Reservacion save(ReservacionEntity reservacion);
    Reservacion update(ReservacionEntity reservacion);
    ReservacionEntity getReferenceById(String id);
    Reservacion updateState(ReservacionEntity reservacion);
    List<Reservacion> findSolapadas(String odontologoId, LocalDateTime fechaInicio, LocalDateTime fechaFin);
    Page<Reservacion> findAllBetween(int page, int size, LocalDateTime fechaInicio, LocalDateTime fechaFin);
    Page<Reservacion> findAllBetweenState(EstadoReservacion estadoReservacion, int page, int size, LocalDateTime fechaInicio, LocalDateTime fechaFin);
    Page<Reservacion> findAllBetweenByOdontologo(int page, int size, String odontoEmail, LocalDateTime fechaInicio, LocalDateTime fechaFin);

    Page<Reservacion> findAllBetweenStateByOdontologo(EstadoReservacion estadoReservacion, int page, int size, String username, LocalDateTime fechaInicio, LocalDateTime fechaFin);

    boolean existsReservationId(String id);

    int updateStateReservation(String id, EstadoReservacionEntity estadoReservacion);

    boolean belongsToOdontologoUser(String id, String username);

    EstadoReservacion findEstadoByReservacionId(String id);

    Page<Reservacion> findAllBetweenByPaciente(int page, int size, String username, LocalDateTime fechaInicio, LocalDateTime fechaFin);

    Page<Reservacion> findAllBetweenStateByPaciente(EstadoReservacion estadoReservacion, int page, int size, String username, LocalDateTime fechaInicio, LocalDateTime fechaFin);

    boolean belongsReservacionIdToPaciente(String id, String username);

    Reservacion findReservacionByIdAndPaciente(String id, String username);

    void reprogramateReservation(Reservacion reservacion, String username);
}
