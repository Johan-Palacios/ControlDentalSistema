package com.sistema.controldental.odontologos.usecase.especialidad;

import com.sistema.controldental.odontologos.domain.model.EspecialidadOdontologo;
import com.sistema.controldental.odontologos.domain.repository.IEspecialidadOdontologoRepositoryPort;
import com.sistema.controldental.odontologos.exceptions.NotFindEspecialidadOdontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.EspecialidadOdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.EspecialidadCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;
import com.sistema.controldental.odontologos.mapper.EspecialidadOdontologoMapper;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EspecialidadOdontologoInteractor implements IEspecialidadOdontologoInteractor {
    private final IEspecialidadOdontologoRepositoryPort especialidadRepository;
    private final Logger logger =  LoggerFactory.getLogger(EspecialidadOdontologoInteractor.class);
    @Override
    public Optional<EspecialidadOdontologo> getById(String id) {
       return especialidadRepository.findById(id);
    }

    @Override
    public EspecialidadOdontologoEntity getReferenceById(String id) {
        return especialidadRepository.getReferenceById(id);
    }

    @Override
    public EspecialidadOdontologoEntity getReferenceByName(String name) {
        return especialidadRepository.getReferenceByName(name);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public EspecialidadOdontologo save(EspecialidadOdontologo especialidadOdontologo) {
        return EspecialidadOdontologoMapper
                .fromEntity(especialidadRepository
                        .save(EspecialidadOdontologoMapper
                        .toEntity(especialidadOdontologo))
                );
    }

    @Override
    public boolean existEspecialidadByName(String name) {
        return especialidadRepository.existeEspecialidadByName(name);
    }

    @Override
    public long count() {
        return especialidadRepository.count();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public EspecialidadOdontologo createEspecialidad(EspecialidadCreateRequest especialidadCreateRequest) {
        EspecialidadOdontologo especialidadOdontologo = EspecialidadOdontologoMapper
                .especialidadRequestToDomain(especialidadCreateRequest);
        return save(especialidadOdontologo);
    }

    @Override
    public EspecialidadResponse getByIdToResponse(String id) {
        EspecialidadOdontologo especialidadOdontologo = getById(id)
                .orElseThrow(() -> new NotFindEspecialidadOdontologo(id));
        return EspecialidadOdontologoMapper.toEspecialidadResponse(especialidadOdontologo);
    }

    @Override
    public Page<EspecialidadResponse> getEspecialidades(int page, int size, String nombre) {
        logger.info("page {} size {} nombre {}" ,page, size, nombre);
        if (nombre != null && !nombre.isBlank()) {
            return especialidadRepository.getEspecialidades(page, size, nombre);
        }
        return especialidadRepository.getEspecialidades(page, size);    }

    @Override
    public List<EspecialidadResponse> getEspecialidades() {
        return especialidadRepository.getAllEspecialidades();
    }

    @Override
    public boolean existEspecialidadById(String id) {
        return especialidadRepository.existeEspecialidadById(id);
    }
}
