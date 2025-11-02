package com.sistema.controldental.odontologos.infraestructure.mysql.repository;

import com.sistema.controldental.odontologos.domain.model.EspecialidadOdontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.EspecialidadOdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

public interface IEspecialidadJpaRepository extends JpaRepository<EspecialidadOdontologoEntity, UUID> {
    Optional<EspecialidadOdontologoEntity> getByNombre(String userEmail);
    Optional<EspecialidadOdontologoEntity> findById(UUID id);
    EspecialidadOdontologoEntity getReferenceById(UUID id);
    Optional<EspecialidadOdontologoEntity> getReferenceByNombre(String name);
    Page<EspecialidadOdontologoEntity> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
    boolean existsByNombre(String name);
}
