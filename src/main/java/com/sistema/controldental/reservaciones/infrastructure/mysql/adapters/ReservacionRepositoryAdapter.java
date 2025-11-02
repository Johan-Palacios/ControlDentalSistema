package com.sistema.controldental.reservaciones.infrastructure.mysql.adapters;

import aj.org.objectweb.asm.commons.Remapper;
import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.mapper.IOdontologoMapper;
import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.domain.repository.IReservacionRepositoryPort;
import com.sistema.controldental.reservaciones.exceptions.NotFindEstadoReservacion;
import com.sistema.controldental.reservaciones.exceptions.NotFindReservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.ReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.mysql.repository.IReservacionJpaRepository;
import com.sistema.controldental.reservaciones.mapper.estadoreservacion.EstadoReservacionMapper;
import com.sistema.controldental.reservaciones.mapper.reservaciones.IReservacionesMapper;
import com.sistema.controldental.reservaciones.mapper.reservaciones.ReservacionesMapper;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class ReservacionRepositoryAdapter implements IReservacionRepositoryPort {
    private final IReservacionJpaRepository  reservacionJpaRepository;
    private final IReservacionesMapper reservacionesMapper;

    @Override
    public Reservacion getReservacionById(String id) {
        return reservacionesMapper
                .fromInfrastructure(reservacionJpaRepository
                        .findById(UUID.fromString(id))
                .orElseThrow(() -> new NotFindEstadoReservacion(id)));
    }

    @Override
    public Reservacion save(ReservacionEntity reservacion) {
        return reservacionesMapper.fromInfrastructure(reservacionJpaRepository.save(reservacion));
    }

    @Override
    public Reservacion update(ReservacionEntity reservacion) {
        return null;
    }

    @Override
    public ReservacionEntity getReferenceById(String id) {
        return null;
    }

    @Override
    public Reservacion updateState(ReservacionEntity reservacion) {
        return null;
    }

    @Override
    public List<Reservacion> findSolapadas(String odontologoId, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return reservacionJpaRepository
                .findSolapadas(UUID.fromString(odontologoId), fechaInicio, fechaFin)
                .stream()
                .map(reservacionesMapper::fromInfrastructure)
                .toList();
    }

    @Override
    public Page<Reservacion> findAllBetween(int page, int size, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return reservacionJpaRepository
                .findByFechaReservaBetween(
                        fechaInicio,
                        fechaFin,
                        PageRequest.of(page, size, Sort.by("fechaReserva").ascending()))
                .map(reservacionesMapper::fromInfrastructure);
    }

    @Override
    public Page<Reservacion> findAllBetweenState(EstadoReservacion estadoReservacion, int page, int size, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        EstadoReservacionEntity estado = reservacionesMapper.toProxy(estadoReservacion);
        return reservacionJpaRepository
                .findByEstadoReservacionAndFechaReservaBetween(
                        estado,
                        fechaInicio,
                        fechaFin,
                        PageRequest.of(page, size, Sort.by("fechaReserva").ascending()))
                .map(reservacionesMapper::fromInfrastructure);
    }

    @Override
    public Page<Reservacion> findAllBetweenByOdontologo(
            int page,
            int size,
            String odontologoEmail,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) {
        return reservacionJpaRepository
                .findByFechaReservaBetweenAndOdontologoUserEmail(
                        fechaInicio,
                        fechaFin,
                        odontologoEmail,
                        PageRequest.of(page, size, Sort.by("fechaReserva").ascending()))
                .map(reservacionesMapper::fromInfrastructure);
    }

    @Override
    public Page<Reservacion> findAllBetweenStateByOdontologo(
            EstadoReservacion estadoReservacion,
            int page,
            int size,
            String username,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) {
        return reservacionJpaRepository
                .findAllByFechaReservaBetweenAndOdontologoUserEmailAndEstadoReservacionNombre(
                        fechaInicio,
                        fechaFin,
                        username,
                        estadoReservacion.getNombre(),
                        PageRequest.of(page, size, Sort.by("fechaReserva").ascending())
                ).map(reservacionesMapper::fromInfrastructure);
    }

    @Override
    public boolean existsReservationId(String id) {
        return reservacionJpaRepository.existsById(UUID.fromString(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateStateReservation(String id, EstadoReservacionEntity estadoReservacion) {
        return reservacionJpaRepository.updateEstadoReservacionOfReservation(UUID.fromString(id), estadoReservacion);
    }

    @Override
    public boolean belongsToOdontologoUser(String id, String username) {
        return reservacionJpaRepository.existsByIdAndOdontologoUserEmail(UUID.fromString(id), username);
    }

    @Override
    public EstadoReservacion findEstadoByReservacionId(String id) {
        return EstadoReservacionMapper
                .fromInfrastructure(reservacionJpaRepository
                        .findEstadoReservacionByReservacionId(UUID.fromString(id)));
    }

    @Override
    public Page<Reservacion> findAllBetweenByPaciente(
            int page,
            int size,
            String username,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) {
        return reservacionJpaRepository
                .findAllByFechaReservaBetweenAndPacienteUserEmail(
                        fechaInicio,
                        fechaFin,
                        username,
                        PageRequest.of(page, size))
                .map(reservacionesMapper::fromInfrastructure);
    }

    @Override
    public Page<Reservacion> findAllBetweenStateByPaciente(EstadoReservacion estadoReservacion, int page, int size, String username, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return reservacionJpaRepository
                .findAllByFechaReservaBetweenAndPacienteUserEmailAndEstadoReservacionNombre(
                        fechaInicio,
                        fechaFin,
                        username,
                        estadoReservacion.getNombre(),
                        PageRequest.of(page, size))
                .map(reservacionesMapper::fromInfrastructure);
    }

    @Override
    public boolean belongsReservacionIdToPaciente(String id, String username) {
        return reservacionJpaRepository.existsByIdAndPacienteUserEmail(UUID.fromString(id), username);
    }

    @Override
    public Reservacion findReservacionByIdAndPaciente(String id, String username) {
        return reservacionesMapper
                .fromInfrastructure(reservacionJpaRepository
                        .findByIdAndPacienteUserEmail(UUID.fromString(id), username)
                .orElseThrow(() -> new NotFindReservacion(id)));
    }

    @Override
    public void reprogramateReservation(Reservacion reservacion, String username) {
        reservacionJpaRepository
                .updateFechaReservaAndFechaFinByReservacionIdAndReservacionOdontologoEmail(
                        reservacion.getFechaReserva(),
                        reservacion.getFechaFin(),
                        UUID.fromString(reservacion.getId()),
                        username
                        );
    }
}