package com.sistema.controldental.pacientes.infraestructure.database.mysql.repository;

import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.PacienteEntity;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteListResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IPacienteJpaRepository extends JpaRepository<PacienteEntity, UUID> {
    Optional<PacienteEntity> findByUserEmail(String userEmail);
    Optional<PacienteEntity> findByUserId(UUID id);
    Page<PacienteEntity> findAll(Pageable pageable);

    List<PacienteEntity> findAllByUserNombreContainingIgnoreCase(String userNombre);
}
