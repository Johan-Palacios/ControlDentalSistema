package com.sistema.controldental.odontologos.usecase.odontologo;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.domain.repository.IOdontologoRepositoryPort;
import com.sistema.controldental.odontologos.exceptions.DuplicatedNoColegiadoException;
import com.sistema.controldental.odontologos.exceptions.NotFindEspecialidadOdontologo;
import com.sistema.controldental.odontologos.exceptions.NotFindOdontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.OdontologoCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.filters.OdontologoFilter;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.*;
import com.sistema.controldental.odontologos.mapper.IOdontologoMapper;
import com.sistema.controldental.odontologos.usecase.especialidad.IEspecialidadOdontologoInteractor;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.domain.model.enumValidator.EstadosEnum;
import com.sistema.controldental.security.domain.model.enumValidator.RolesEnum;
import com.sistema.controldental.security.usecase.users.IUserInteractor;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class OdontologoInteractor implements  IOdontologoInteractor {
    private final IEspecialidadOdontologoInteractor especialidadOdontologoInteractor;
    private final IUserInteractor  userInteractor;
    private final IOdontologoMapper odontologoMapper;
    private final IOdontologoRepositoryPort odontologoRepository;
    private final IOdontologoMapper odontoMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Odontologo save(OdontologoCreateRequest odontologo) {
        if (!especialidadOdontologoInteractor.existEspecialidadById(odontologo.especialidad()))
        {
            throw new NotFindEspecialidadOdontologo(odontologo.especialidad());
        }
        if (existNoColegiado(odontologo.noColegiado())) {
            throw new DuplicatedNoColegiadoException(odontologo.noColegiado());
        }
        User user = odontologoMapper.OdontologoCreateToUser(odontologo);
        User createdUser = userInteractor.saveUser(
                user,
                EstadosEnum.ACTIVO.getValue(),
                RolesEnum.ODONTOLOGO.getValue()
        );
        Odontologo odontologoToSave = odontologoMapper.CreateRequestToOdontologo(odontologo);
        odontologoToSave.setUsuario(createdUser);
        return odontologoRepository.save(odontoMapper.toEntity(odontologoToSave));
    }

    @Override
    @NonNull
    public Odontologo getById(String id) {
        return odontologoRepository.getById(id);
    }

    @Override
    public OdontologoEntity getReferenceById(String id) {
        return odontologoRepository.getReferenceById(id);
    }

    @Override
    public Odontologo getByEmail(String email) {
        return null;
    }

    @Override
    public boolean existNoColegiado(int number) {
        return odontologoRepository.existNoColegiado(number);
    }

    @Override
    public boolean existOdontologoById(String id) {
        return odontologoRepository.existOdontologoById(id);
    }

    @Override
    public Page<OdontologoResponse> getOdontologos(int page, int size, OdontologoFilter filter) {
        return odontologoRepository.getOdontologos(page, size, filter);
    }

    @Override
    public OdontologoResponse getByIdToResponse(String id) {
        return odontologoRepository.getOdontologo(id).orElseThrow(() -> new NotFindOdontologo(id));
    }

    @Override
    public StatsOdontologosResponse getStats() {
        int noEspecialidades = Math.toIntExact(especialidadOdontologoInteractor.count() - 1);
        int noOdontologos = Math.toIntExact(odontologoRepository.count());
        return StatsOdontologosResponse.builder()
                .noEspecialidades(noEspecialidades)
                .noOdontologos(noOdontologos)
                .build();
    }

    @Override
    public OdontologoListResponse getListOdontologosByEspecialidad(String id) {
        List<OdontologoResponse> listOdontologos = odontologoRepository.getOdontologoByEspecialidadId(id)
                .stream()
                .map(odontologoMapper::toResponse)
                .toList();
        return OdontologoListResponse.builder()
                .odontologos(listOdontologos)
                .build();
    }

    @Override
    public OdontologoListResponse getListOdontologos() {
        List<OdontologoResponse> list =  odontologoRepository.getListOdontologos().stream().map(odontoMapper::toResponse).toList();
        return OdontologoListResponse.builder()
                .odontologos(list)
                .build();
    }
}
