package com.sistema.controldental.recepcionista.infrastructure.rest;

import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;
import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.create.RecepcionistaCreateRequest;
import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.view.RecepcionistaResponse;
import com.sistema.controldental.recepcionista.usecase.IRecepcionistaInteractor;
import com.sistema.controldental.shared.api.ApiResponse;
import com.sistema.controldental.shared.infraestructure.config.AppConfig;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(AppConfig.API_BASE_PATH + "/recepcionista")
@AllArgsConstructor
class RecepcionistaRestController {
    private final IRecepcionistaInteractor  recepcionistaInteractor;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping()
    public ApiResponse<RecepcionistaResponse> saveRecepcionista(@RequestBody @Valid RecepcionistaCreateRequest request) {
        RecepcionistaResponse response = recepcionistaInteractor.save(request);
        return ApiResponse.success(response, "recepcionista creado con éxito");
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping()
    public ApiResponse<PagedModel<EntityModel<RecepcionistaResponse>>> listarRecepcionistas(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            PagedResourcesAssembler<RecepcionistaResponse> assembler
    ) {
        Page<RecepcionistaResponse> especialidadPage = recepcionistaInteractor.findAll(page, size);
        PagedModel<EntityModel<RecepcionistaResponse>> pagedModel = assembler.toModel(especialidadPage);
        return ApiResponse.success(pagedModel,"Lista de pacientes obtenida");
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ApiResponse<RecepcionistaResponse> getRecepcionistaById(@PathVariable String id) {
        RecepcionistaResponse response = recepcionistaInteractor.findById(id);
        return ApiResponse.success(response, null);
    }


}
