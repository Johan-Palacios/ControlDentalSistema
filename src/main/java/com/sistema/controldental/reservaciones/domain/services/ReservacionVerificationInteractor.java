package com.sistema.controldental.reservaciones.domain.services;

import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.domain.models.enumData.EstadoReservacionEnum;
import com.sistema.controldental.reservaciones.domain.repository.IReservacionRepositoryPort;
import com.sistema.controldental.reservaciones.exceptions.domain.NullStatesOfReservation;
import com.sistema.controldental.reservaciones.exceptions.domain.OcuppiedReservation;
import com.sistema.controldental.reservaciones.exceptions.domain.WrongDateStartAndEnd;
import com.sistema.controldental.reservaciones.exceptions.domain.WrongFlowOfReservation;
import com.sistema.controldental.reservaciones.usecase.reservacion.IReservacionesInteractor;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ReservacionVerificationInteractor implements IReservacionesVerificationInteractor {
    private final IReservacionRepositoryPort reservacionRepositoryPort;
    private final Logger logger = LoggerFactory.getLogger(ReservacionVerificationInteractor.class);

    @Override
    public void VerificarReservacion(@Valid Reservacion reservacion) {
        LocalDateTime inicio = reservacion.getFechaReserva();
        LocalDateTime fin = reservacion.getFechaFin();

        if (!inicio.isBefore(fin)) {
            throw new WrongDateStartAndEnd();
        }

        if (reservacion.getEstadoReservacion().getNombre().equals(EstadoReservacionEnum.CONFIRMADA.getValue())) {
            List<Reservacion> solapes =
                    reservacionRepositoryPort.findSolapadas(
                            reservacion.getOdontologo().getId(),
                            inicio,
                            fin
                    );
            String detallesSolapes = solapes.stream()
                    .map(r -> "ID: " + r.getId() + ", Inicio: " + r.getFechaReserva() + ", Fin: " + r.getFechaFin())
                    .collect(Collectors.joining(" | ", "Solapamientos: [", "]"));

            logger.info(detallesSolapes);

            if (!solapes.isEmpty()) {
                throw new OcuppiedReservation();
            }
        }
    }

    @Override
    public void VerificarSecuenciaDeEstados(EstadoReservacion estado, EstadoReservacion siguienteEstado) {
        if (estado == null || siguienteEstado == null) {
            throw new NullStatesOfReservation();
        }

        String actual = estado.getNombre();
        String siguiente = siguienteEstado.getNombre();

        if (actual.equals(EstadoReservacionEnum.CANCELADA.getValue()) ||
                actual.equals(EstadoReservacionEnum.COMPLETADA.getValue())) {
            throw new WrongFlowOfReservation();
        }

        Map<String, Set<String>> transicionesValidas = Map.of(
                EstadoReservacionEnum.PENDIENTE.getValue(), Set.of(
                        EstadoReservacionEnum.CONFIRMADA.getValue(),
                        EstadoReservacionEnum.CANCELADA.getValue()
                ),
                EstadoReservacionEnum.CONFIRMADA.getValue(), Set.of(
                        EstadoReservacionEnum.EN_CURSO.getValue(),
                        EstadoReservacionEnum.CANCELADA.getValue(),
                        EstadoReservacionEnum.REPROGRAMADA.getValue()
                ),
                EstadoReservacionEnum.EN_CURSO.getValue(), Set.of(
                        EstadoReservacionEnum.COMPLETADA.getValue(),
                        EstadoReservacionEnum.NO_ASISTIO.getValue()
                ),
                EstadoReservacionEnum.NO_ASISTIO.getValue(), Set.of(
                        EstadoReservacionEnum.REPROGRAMADA.getValue(),
                        EstadoReservacionEnum.CANCELADA.getValue()
                ),
                EstadoReservacionEnum.REPROGRAMADA.getValue(), Set.of(
                        EstadoReservacionEnum.CONFIRMADA.getValue(),
                        EstadoReservacionEnum.CANCELADA.getValue()
                )
        );

        Set<String> posibles = transicionesValidas.getOrDefault(actual, Set.of());

        if (!posibles.contains(siguiente)) {
            throw new WrongFlowOfReservation();
        }
    }
}