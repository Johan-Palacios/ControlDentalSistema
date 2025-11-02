package com.sistema.controldental.pacientes.infraestructure.rest;

import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteCreateRequest;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteListResponse;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteResponse;
import com.sistema.controldental.pacientes.usecase.paciente.IPacienteInteractor;
import com.sistema.controldental.shared.api.ApiResponse;
import com.sistema.controldental.shared.infraestructure.config.AppConfig;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.hateoas.PagedModel;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConfig.API_BASE_PATH + "/paciente")
@AllArgsConstructor
class PacienteController {
    private final IPacienteInteractor pacienteInteractor;

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'ODONTOLOGO')")
    @PostMapping()
    public ApiResponse<Void> createPaciente(@RequestBody @Valid PacienteCreateRequest pacienteCreateRequest) {
        pacienteInteractor.save(pacienteCreateRequest);
        return ApiResponse.success(null, "");
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'ODONTOLOGO')")
    @GetMapping()
    public ApiResponse<PagedModel<EntityModel<PacienteResponse>>> listarPacientes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            PagedResourcesAssembler<PacienteResponse> assembler
    ) {
        Page<PacienteResponse> pacientesPage = pacienteInteractor.getPacientes(page, size);
        PagedModel<EntityModel<PacienteResponse>> pagedModel = assembler.toModel(pacientesPage);
        return ApiResponse.success(pagedModel,"Lista de pacientes obtenida");
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'ODONTOLOGO')")
    @GetMapping("/{id}")
    public ApiResponse<PacienteResponse> getPacienteById(@PathVariable String id) {
        PacienteResponse paciente = pacienteInteractor.getByIdToResponse(id);
        return ApiResponse.success(paciente,"Paciente obtenido");
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @GetMapping("/all")
    public ApiResponse<PacienteListResponse> getPacientesList(
            @RequestParam(required = false) String nombre
    ){
        PacienteListResponse pacientes = pacienteInteractor.getPacientesList(nombre);
        return ApiResponse.success(pacientes, "Pacientes Obtenidos");

    }

}
