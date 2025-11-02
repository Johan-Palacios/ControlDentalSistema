package com.sistema.controldental.odontologos.infraestructure.mysql.repository;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IOdontologoJpaRepository extends JpaRepository<OdontologoEntity, UUID>, JpaSpecificationExecutor<OdontologoEntity> {
    Optional<OdontologoEntity> findByUserEmail(String userEmail);
    boolean existsByNoColegiado(int noColegiado);

    OdontologoEntity getById(UUID id);

    List<OdontologoEntity> findAllByEspecialidadOdontologoId(UUID especialidadOdontologoId);
}
