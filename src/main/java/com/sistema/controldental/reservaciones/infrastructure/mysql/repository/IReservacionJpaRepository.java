package com.sistema.controldental.reservaciones.infrastructure.mysql.repository;

import aj.org.objectweb.asm.commons.Remapper;
import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.ReservacionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IReservacionJpaRepository extends JpaRepository<ReservacionEntity, UUID> {
    @Query("""
        SELECT r FROM ReservacionEntity r
        WHERE r.odontologo.id = :idOdontologo
        AND r.estadoReservacion.nombre = 'CONFIRMADA'
        AND r.fechaReserva < :fechaFin
        AND :fechaReserva < r.fechaFin
    """)
    List<ReservacionEntity> findSolapadas(
            UUID idOdontologo,
            LocalDateTime fechaReserva,
            LocalDateTime fechaFin
    );
    Page<ReservacionEntity> findByFechaReservaBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin, Pageable page);

    Page<ReservacionEntity> findByEstadoReservacionAndFechaReservaBetween(EstadoReservacionEntity estadoReservacion, LocalDateTime fechaReservaAfter, LocalDateTime fechaReservaBefore, Pageable page);

    Page<ReservacionEntity> findByFechaReservaBetweenAndOdontologoUserEmail(LocalDateTime fechaReservaAfter, LocalDateTime fechaReservaBefore, String odontologoEmail, Pageable page);

    Page<ReservacionEntity> findAllByFechaReservaBetweenAndOdontologoUserEmailAndEstadoReservacionNombre(LocalDateTime fechaReservaAfter, LocalDateTime fechaReservaBefore, String odontologoUserEmail, String estadoReservacionNombre, Pageable page);

    @Modifying
    @Transactional
    @Query("""
        UPDATE ReservacionEntity r 
        SET r.estadoReservacion = :estado 
        WHERE r.id = :id
    """)
    int updateEstadoReservacionOfReservation(@Param("id") UUID id, @Param("estado") EstadoReservacionEntity estado);

    boolean existsByIdAndOdontologoUserEmail(UUID id, String odontologoUserEmail);

    @Query("""
    SELECT r.estadoReservacion FROM ReservacionEntity r WHERE r.id = :id
    """)
    EstadoReservacionEntity findEstadoReservacionByReservacionId(@Param("id") UUID uuid);

    Page<ReservacionEntity> findAllByFechaReservaBetweenAndPacienteUserEmail(LocalDateTime fechaReservaAfter, LocalDateTime fechaReservaBefore, String pacienteUserEmail, Pageable page);

    Page<ReservacionEntity> findAllByFechaReservaBetweenAndPacienteUserEmailAndEstadoReservacionNombre(LocalDateTime fechaReservaAfter, LocalDateTime fechaReservaBefore, String pacienteUserEmail, String estadoReservacionNombre, Pageable page);

    boolean existsByIdAndPacienteUserEmail(UUID id, String pacienteUserEmail);

    Optional<ReservacionEntity> findByIdAndPacienteUserEmail(UUID id, String pacienteUserEmail);

    @Modifying
    @Transactional
    @Query("""
        UPDATE ReservacionEntity r 
        SET r.fechaReserva = :fechaReserva,
        r.fechaFin = :fechaFin
        WHERE r.id = :id AND r.odontologo.user.email = :userEmail
    """)
    void updateFechaReservaAndFechaFinByReservacionIdAndReservacionOdontologoEmail(@Param("fechaReserva") LocalDateTime fechaReserva,@Param("fechaFin") LocalDateTime fechaFin, @Param("id") UUID id, @Param("userEmail") String userEmail);
}
