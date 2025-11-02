package com.sistema.controldental.reservaciones.infrastructure.rest;

import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.create.CreateReservacion;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.edit.ReprogramateRequest;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.EstadoReservacionResponse;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.EstadoReservacionesResponseList;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.ReservacionResponse;
import com.sistema.controldental.reservaciones.usecase.reservacion.IReservacionesInteractor;
import com.sistema.controldental.reservaciones.usecase.reservacion.ReservacionesInteractor;
import com.sistema.controldental.shared.api.ApiResponse;
import com.sistema.controldental.shared.infraestructure.config.AppConfig;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping(AppConfig.API_BASE_PATH + "/reservaciones")
@AllArgsConstructor
class ReservacionesController {
    private final IReservacionesInteractor reservacionesInteractor;

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'ODONTOLOGO')")
    @PostMapping()
    public ApiResponse<ReservacionResponse> createReservacion(
            @RequestBody
            @Valid CreateReservacion createReservacion) {
        ReservacionResponse reservacionResponse = reservacionesInteractor.save(createReservacion);
        return ApiResponse.success(reservacionResponse, "{reservacion.response.created}");
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @GetMapping("")
    public ApiResponse<PagedModel<EntityModel<ReservacionResponse>>> listarReservaciones(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String estado,
            @RequestParam(required = true)
            LocalDateTime fechaInicio,
            @RequestParam(required = true)
            LocalDateTime fechaFin,
            PagedResourcesAssembler<ReservacionResponse> assembler
    ) {
        Page<ReservacionResponse> reservacionPage = reservacionesInteractor.getReservacionesPage(page, size, estado, fechaInicio, fechaFin);
        PagedModel<EntityModel<ReservacionResponse>> pagedModel = assembler.toModel(reservacionPage);
        return ApiResponse.success(pagedModel,"Lista de odontologos obtenida");
    }


    @PreAuthorize("hasAnyRole('ODONTOLOGO')")
    @GetMapping("/odontologo")
    public ApiResponse<PagedModel<EntityModel<ReservacionResponse>>> listarReservacionesOdontologo(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String estado,
            @RequestParam(required = true)
            LocalDateTime fechaInicio,
            @RequestParam(required = true)
            LocalDateTime fechaFin,
            PagedResourcesAssembler<ReservacionResponse> assembler
    ) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Page<ReservacionResponse> reservacionPage = reservacionesInteractor.getReservacionesPageByOdontologo(page, size, estado, username, fechaInicio, fechaFin);
        PagedModel<EntityModel<ReservacionResponse>> pagedModel = assembler.toModel(reservacionPage);
        return ApiResponse.success(pagedModel,"Lista de reservaciones obtenida");
    }

    @PreAuthorize("hasRole('ODONTOLOGO')")
    @PatchMapping("/odontologo/reprogramate/{id}")
    public ApiResponse<ReservacionResponse> reprogramateReservacion(@PathVariable String id, @RequestBody @Valid ReprogramateRequest reprogramateRequest) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        reservacionesInteractor.reprogramateReservationOfOdontologo(id, reprogramateRequest, username);
        return ApiResponse.success(null, "Repgrogramación Efectuada");

    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @GetMapping("{id}")
    public ApiResponse<ReservacionResponse> getReservacionById(@PathVariable String id) {
        ReservacionResponse response = reservacionesInteractor.getReservacionAdminById(id);
        return ApiResponse.success(response, "");
    }


    @PreAuthorize("hasAnyRole('PACIENTE')")
    @GetMapping("/paciente")
    public ApiResponse<PagedModel<EntityModel<ReservacionResponse>>> listarReservacionesPaciente(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String estado,
            @RequestParam(required = true)
            LocalDateTime fechaInicio,
            @RequestParam(required = true)
            LocalDateTime fechaFin,
            PagedResourcesAssembler<ReservacionResponse> assembler
    ) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Page<ReservacionResponse> reservacionPage = reservacionesInteractor.getReservacionesPageByPaciente(page, size, estado, username, fechaInicio, fechaFin);
        PagedModel<EntityModel<ReservacionResponse>> pagedModel = assembler.toModel(reservacionPage);
        return ApiResponse.success(pagedModel,"Lista de reservaciones obtenida");
    }

    @PreAuthorize("hasRole('PACIENTE')")
    @GetMapping("/paciente/{id}")
    public ApiResponse<ReservacionResponse> getReservacionByIdForPaciente(@PathVariable String id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        ReservacionResponse response = reservacionesInteractor.getReservacionIdAndByPaciente(username, id);
        return ApiResponse.success(response, "");
    }

    @PreAuthorize("hasRole('ODONTOLOGO')")
    @PatchMapping("/odontologo/estado/aceptar/{id}")
    public ApiResponse<ReservacionResponse> updateAcceptEstadoReservacion(@PathVariable String id)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        reservacionesInteractor.updateAcceptReservation(id, username);
        return ApiResponse.success(null, "Estado Actualizado");
    }

    @PreAuthorize("hasRole('ODONTOLOGO')")
    @PatchMapping("/odontologo/estado/cancelar/{id}")
    public ApiResponse<ReservacionResponse> updateCancelEstadoReservacion(@PathVariable String id)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        reservacionesInteractor.updateCancelReservation(id, username);
        return ApiResponse.success(null, "Estado Actualizado");
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'ODONTOLOGO', 'PACIENTE')")
    @GetMapping("/estados/list")
    public ApiResponse<EstadoReservacionesResponseList> getEstadosReservacionesList(){
        EstadoReservacionesResponseList estados = reservacionesInteractor.getAllReservacionesList();
        return ApiResponse.success(estados, "Estados obtenidos");
    }
}
