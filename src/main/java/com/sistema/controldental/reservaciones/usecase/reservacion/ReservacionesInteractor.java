package com.sistema.controldental.reservaciones.usecase.reservacion;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.exceptions.NotFindOdontologo;
import com.sistema.controldental.odontologos.usecase.odontologo.IOdontologoInteractor;
import com.sistema.controldental.pacientes.domain.model.Paciente;
import com.sistema.controldental.pacientes.exceptions.NotFindPaciente;
import com.sistema.controldental.pacientes.usecase.paciente.IPacienteInteractor;
import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.domain.models.enumData.EstadoReservacionEnum;
import com.sistema.controldental.reservaciones.domain.repository.IReservacionRepositoryPort;
import com.sistema.controldental.reservaciones.domain.services.IReservacionesVerificationInteractor;
import com.sistema.controldental.reservaciones.exceptions.NotFindEstadoReservacion;
import com.sistema.controldental.reservaciones.exceptions.NotFindReservacion;
import com.sistema.controldental.reservaciones.exceptions.domain.WrongFlowOfReservation;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.ReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.create.CreateReservacion;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.edit.ReprogramateRequest;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.EstadoReservacionResponse;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.EstadoReservacionesResponseList;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.ReservacionResponse;
import com.sistema.controldental.reservaciones.mapper.estadoreservacion.EstadoReservacionMapper;
import com.sistema.controldental.reservaciones.mapper.reservaciones.IReservacionesMapper;
import com.sistema.controldental.reservaciones.usecase.estadoreservacion.IEstadoReservacionInteractor;
import com.sistema.controldental.security.infraestructure.database.exceptions.NotFindUser;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservacionesInteractor implements IReservacionesInteractor {
    private final IReservacionRepositoryPort reservacionRepository;
    private final IPacienteInteractor pacienteInteractor;
    private final IOdontologoInteractor odontologoInteractor;
    private final IEstadoReservacionInteractor  estadoInteractor;
    private final IReservacionesMapper  reservacionesMapper;
    private final IReservacionesVerificationInteractor  reservacionesVerificationInteractor;
    private final Logger logger = LoggerFactory.getLogger(ReservacionesInteractor.class);

    @Override
    public Reservacion getReservacionById(String id) {
        return reservacionRepository.getReservacionById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ReservacionResponse save(CreateReservacion createReservacion) {
        if (!odontologoInteractor.existOdontologoById(createReservacion.idOdontologo())) {
            throw new NotFindOdontologo(createReservacion.idOdontologo());
        }
        if (!pacienteInteractor.existsPacienteById(createReservacion.idPaciente()))
        {
            throw new NotFindPaciente(createReservacion.idPaciente());
        }
        Odontologo odontologo = odontologoInteractor.getById(createReservacion.idOdontologo());
        Paciente paciente = pacienteInteractor.getById(createReservacion.idPaciente())
                .orElseThrow(() -> new NotFindPaciente(createReservacion.idPaciente()));
        EstadoReservacion estado = estadoInteractor.getByName(EstadoReservacionEnum.PENDIENTE.getValue());
        Reservacion reservacion = reservacionesMapper.toDomain(createReservacion, paciente, odontologo, estado);

        reservacionesVerificationInteractor.VerificarReservacion(reservacion);

        return reservacionesMapper.toResponse(reservacionRepository.save(reservacionesMapper.toEntity(reservacion)));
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
    public Reservacion getReservacionByEstado(String estado) {
        return null;
    }

    @Override
    public Reservacion setReservacionEstado(String estado) {
        return null;
    }

    @Override
    public EstadoReservacionesResponseList getAllReservacionesList() {
        List<EstadoReservacionResponse> estados = estadoInteractor
                .getAll()
                .stream()
                .map(EstadoReservacionMapper::toResponse)
                .toList();
        return EstadoReservacionesResponseList.builder()
                .estadoReservaciones(estados)
                .build();
    }

    @Override
    public Page<ReservacionResponse> getReservacionesPage(int page, int size, String estado, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        if (estado == null || estado.isEmpty()){
            return reservacionRepository.findAllBetween(page, size, fechaInicio, fechaFin).map(reservacionesMapper::toResponse);
        }
        if(!estadoInteractor.existsByName(estado))
        {
            throw new NotFindEstadoReservacion(estado);
        }
        EstadoReservacion estadoReservacion = estadoInteractor.getByName(estado);
        return reservacionRepository.findAllBetweenState(estadoReservacion, page, size,  fechaInicio, fechaFin).map(reservacionesMapper::toResponse);
    }

    @Override
    public Page<ReservacionResponse> getReservacionesPageByOdontologo(
            int page,
            int size,
            String estado,
            String username,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) {
        if (username == null || username.isEmpty()){
            throw new NotFindUser(username);
        }
        if (estado == null || estado.isEmpty()){
            return reservacionRepository
                    .findAllBetweenByOdontologo(page, size, username, fechaInicio, fechaFin)
                    .map(reservacionesMapper::toResponse);
        }
        if(!estadoInteractor.existsByName(estado))
        {
            throw new NotFindEstadoReservacion(estado);
        }
        EstadoReservacion estadoReservacion = estadoInteractor.getByName(estado);
        return reservacionRepository.findAllBetweenStateByOdontologo(estadoReservacion, page, size, username,  fechaInicio, fechaFin).map(reservacionesMapper::toResponse);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateAcceptReservation(String id, String username) {
        if(!reservacionRepository.existsReservationId(id) && !reservacionRepository.belongsToOdontologoUser(username, id)){
            throw new NotFindReservacion(id);
        };
        EstadoReservacion estadoDomain = reservacionRepository.findEstadoByReservacionId(id);
        if (estadoDomain.getNombre().equals(EstadoReservacionEnum.REPROGRAMADA.getValue()))
        {
            throw new WrongFlowOfReservation();
        }
        EstadoReservacion estadoAccept = EstadoReservacionMapper.fromEnum(EstadoReservacionEnum.CONFIRMADA);
        reservacionesVerificationInteractor.VerificarSecuenciaDeEstados(estadoDomain, estadoAccept);
        EstadoReservacionEntity estado = estadoInteractor.getReferenceByName(EstadoReservacionEnum.CONFIRMADA.getValue());
        int query = reservacionRepository.updateStateReservation(id, estado);
        if (query == 0){
            throw new NotFindReservacion(id);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateCancelReservation(String id, String username) {
        if(!reservacionRepository.existsReservationId(id) && !reservacionRepository.belongsToOdontologoUser(username, id)){
            throw new NotFindReservacion(id);
        };
        EstadoReservacion estadoDomain = reservacionRepository.findEstadoByReservacionId(id);
        EstadoReservacion estadoCancel = EstadoReservacionMapper.fromEnum(EstadoReservacionEnum.CANCELADA);
        reservacionesVerificationInteractor.VerificarSecuenciaDeEstados(estadoDomain, estadoCancel);
        EstadoReservacionEntity estado = estadoInteractor.getReferenceByName(EstadoReservacionEnum.CANCELADA.getValue());
        int query = reservacionRepository.updateStateReservation(id, estado);
        if (query == 0){
            throw new NotFindReservacion(id);
        }
    }

    @Override
    public Page<ReservacionResponse> getReservacionesPageByPaciente(
            int page,
            int size,
            String estado,
            String username,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) {
        if (username == null || username.isEmpty()){
            throw new NotFindUser(username);
        }
        if (estado == null || estado.isEmpty()){
            return reservacionRepository
                    .findAllBetweenByPaciente(page, size, username, fechaInicio, fechaFin)
                    .map(reservacionesMapper::toResponse);
        }
        if(!estadoInteractor.existsByName(estado))
        {
            throw new NotFindEstadoReservacion(estado);
        }
        EstadoReservacion estadoReservacion = estadoInteractor.getByName(estado);
        return reservacionRepository.findAllBetweenStateByPaciente(estadoReservacion, page, size, username,  fechaInicio, fechaFin).map(reservacionesMapper::toResponse);
    }

    @Override
    public ReservacionResponse getReservacionIdAndByPaciente(String username, String id) {
        if (username == null || username.isEmpty()){
            throw new NotFindUser(username);
        }
        if (id == null || id.isEmpty() || !reservacionRepository.existsReservationId(id)) {
            throw new NotFindReservacion(id);
        }
        logger.info(id);
        if (!reservacionRepository.belongsReservacionIdToPaciente(id, username))
        {
            throw new NotFindReservacion(username);
        }
        logger.info("nose");


        return reservacionesMapper.toResponse(reservacionRepository.findReservacionByIdAndPaciente(id, username));
    }

    @Override
    public ReservacionResponse getReservacionAdminById(String id) {
        return reservacionesMapper.toResponse(getReservacionById(id));
    }

    @Override
    public void reprogramateReservationOfOdontologo(String id, ReprogramateRequest reprogramateRequest, String username) {
        if (username == null || username.isEmpty()){
            throw new NotFindUser(username);
        }
        if (id == null || id.isEmpty() || !reservacionRepository.existsReservationId(id)) {
            throw new NotFindReservacion(id);
        }

        Reservacion reservacion = reservacionRepository.getReservacionById(id);
        reservacion.setFechaReserva(reprogramateRequest.fechaReservacion());
        reservacion.setFechaFin(reprogramateRequest.fechaFin());
        reservacionesVerificationInteractor.VerificarReservacion(reservacion);

        reservacionRepository.reprogramateReservation(reservacion, username);

    }
}
