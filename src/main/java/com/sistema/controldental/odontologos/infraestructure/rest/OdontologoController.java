package com.sistema.controldental.odontologos.infraestructure.rest;

import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.EspecialidadCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.OdontologoCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.filters.OdontologoFilter;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.*;
import com.sistema.controldental.odontologos.usecase.especialidad.IEspecialidadOdontologoInteractor;
import com.sistema.controldental.odontologos.usecase.odontologo.IOdontologoInteractor;
import com.sistema.controldental.shared.api.ApiResponse;
import com.sistema.controldental.shared.infraestructure.config.AppConfig;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConfig.API_BASE_PATH + "/odontologo")
@AllArgsConstructor
class OdontologoController {
    private final IOdontologoInteractor odontologoInteractor;
    private final IEspecialidadOdontologoInteractor especialidadOdontologoInteractor;

    @PostMapping()
    public ApiResponse<Void> createOdontologo(
            @RequestBody
            @Valid
            OdontologoCreateRequest odontologoCreateRequest){
        odontologoInteractor.save(odontologoCreateRequest);
        return ApiResponse.success(null, "Odontologo Creado");
    }


    @GetMapping()
    public ApiResponse<PagedModel<EntityModel<OdontologoResponse>>> listarOdontologo(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String especialidad,
            @RequestParam(required = false) String email,
            PagedResourcesAssembler<OdontologoResponse> assembler
    ) {
        OdontologoFilter filter = OdontologoFilter.builder()
                .nombre(nombre)
                .especialidad(especialidad)
                .email(email)
                .build();

        Page<OdontologoResponse> odontologosPage = odontologoInteractor.getOdontologos(page, size, filter);
        PagedModel<EntityModel<OdontologoResponse>> pagedModel = assembler.toModel(odontologosPage);
        return ApiResponse.success(pagedModel,"Lista de odontologos obtenida");
    }

    @GetMapping("{id}")
    public ApiResponse<OdontologoResponse> getOdontologoById(@PathVariable String id){
        OdontologoResponse odontologoResponse = odontologoInteractor.getByIdToResponse(id);
        return ApiResponse.success(odontologoResponse, "Odontologo obtenido");
    }


    @PostMapping("/especialidad")
    public ApiResponse<Void> createEspecialidadOdontologo(
            @RequestBody
            @Valid
            EspecialidadCreateRequest especialidadCreateRequest) {
        especialidadOdontologoInteractor.createEspecialidad(especialidadCreateRequest);
        return ApiResponse.success(null, "Especialidad Creado");
    }

    @GetMapping("/especialidad")
    public ApiResponse<PagedModel<EntityModel<EspecialidadResponse>>> listarEspecialidad(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String nombre,
            PagedResourcesAssembler<EspecialidadResponse> assembler
    ) {
        Page<EspecialidadResponse> especialidadPage = especialidadOdontologoInteractor.getEspecialidades(page, size, nombre);
        PagedModel<EntityModel<EspecialidadResponse>> pagedModel = assembler.toModel(especialidadPage);
        return ApiResponse.success(pagedModel,"Lista de pacientes obtenida");
    }

    @GetMapping("/especialidad/{id}")
    public ApiResponse<EspecialidadResponse> getEspecialidadById(@PathVariable String id){
        EspecialidadResponse especialidadResponse = especialidadOdontologoInteractor.getByIdToResponse(id);
        return ApiResponse.success(especialidadResponse, "Especialidad obtenida");
    }

    @GetMapping("/stats")
    public ApiResponse<StatsOdontologosResponse> getStatsOdontologos() {
        StatsOdontologosResponse stats = odontologoInteractor.getStats();
        return ApiResponse.success(stats, "Estadisticas Obtenidas");
    }

    @GetMapping("/especialidad/all")
    public ApiResponse<EspecialidadesListResponse> getEspecialidades(){
        List<EspecialidadResponse> list = especialidadOdontologoInteractor.getEspecialidades();
        EspecialidadesListResponse especialidades = EspecialidadesListResponse.builder()
                .especialidades(list)
                .build();
        return ApiResponse.success(especialidades, "Especialidades Obtenidas");
    }

    @GetMapping("/by-especialidad")
    public ApiResponse<OdontologoListResponse> getAllOdontologos(
            @RequestParam(required = false, name = "id") String id) {
        OdontologoListResponse listResponse = odontologoInteractor.getListOdontologosByEspecialidad(id);
        return ApiResponse.success(listResponse, "Odontólogos Obtenidos");
    }

    @GetMapping("/list/all")
    public ApiResponse<OdontologoListResponse> getAllOdontologos(){
        OdontologoListResponse listResponse = odontologoInteractor.getListOdontologos();
        return ApiResponse.success(listResponse, "");
    }
}