package com.sistema.controldental.odontologos.mapper;

import com.sistema.controldental.odontologos.domain.model.EspecialidadOdontologo;
import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.EspecialidadOdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.OdontologoCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.OdontologoResponse;
import com.sistema.controldental.odontologos.usecase.especialidad.IEspecialidadOdontologoInteractor;
import com.sistema.controldental.odontologos.usecase.odontologo.IOdontologoInteractor;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.database.mapper.UserMapper;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import com.sistema.controldental.security.usecase.users.IUserInteractor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class OdontologoMapper implements IOdontologoMapper {
    private final IEspecialidadOdontologoInteractor especialidadInteractor;
    private final IUserInteractor userInteractor;

    public Odontologo fromEntity(OdontologoEntity entity) {
        return Odontologo.builder()
                .id(entity.getId().toString())
                .especialidad(EspecialidadOdontologoMapper.fromEntity(entity.getEspecialidadOdontologo()))
                .noColegiado(entity.getNoColegiado())
                .usuario(UserMapper.userEntityToUser(entity.getUser()))
                .build();
    }

    public User OdontologoCreateToUser(OdontologoCreateRequest odontologoCreateRequest) {
        return User.builder()
                .nombre(odontologoCreateRequest.nombre())
                .email(odontologoCreateRequest.email())
                .hashPassword(odontologoCreateRequest.password())
                .build();
    }

    @Override
    public Odontologo CreateRequestToOdontologo(OdontologoCreateRequest request) {
        EspecialidadOdontologo especialidadOdontologo = EspecialidadOdontologo.builder()
                .id(request.especialidad())
                .build();
        return Odontologo.builder()
                .noColegiado(request.noColegiado())
                .especialidad(especialidadOdontologo)
                .build();
    }

    @Override
    public OdontologoResponse toResponse(Odontologo odontologo) {
        EspecialidadResponse especialidad = EspecialidadResponse.builder()
                .id(odontologo.getId())
                .nombre(odontologo.getEspecialidad().getNombre())
                .build();
        return OdontologoResponse.builder()
                .id(odontologo.getId())
                .nombre(odontologo.getUsuario().getNombre())
                .imagen(odontologo.getUsuario().getImagen())
                .noColegiado(odontologo.getNoColegiado())
                .especialidadResponse(especialidad)
                .build();
    }

    public OdontologoEntity toEntity(Odontologo odontologo) {
        EspecialidadOdontologoEntity entityEspecialidad = especialidadInteractor
               .getReferenceById(odontologo.getEspecialidad().getId());
        UserEntity userEntity = userInteractor.getReferenceById(odontologo.getUsuario().getId());

        return OdontologoEntity.builder()
                .especialidadOdontologo(entityEspecialidad)
                .user(userEntity)
                .noColegiado(odontologo.getNoColegiado())
                .build();
    }

    public OdontologoResponse fromInfrastructureToResponse(OdontologoEntity odontologo) {
        EspecialidadResponse especialidadResponse = EspecialidadResponse.builder()
                .nombre(odontologo.getEspecialidadOdontologo().getNombre())
                .id(odontologo.getEspecialidadOdontologo().getId().toString())
                .build();
        return OdontologoResponse.builder()
                .id(odontologo.getId().toString())
                .especialidadResponse(especialidadResponse)
                .noColegiado(odontologo.getNoColegiado())
                .nombre(odontologo.getUser().getNombre())
                .imagen(odontologo.getUser().getImagen())
                .build();
    }
}
