package com.sistema.controldental.odontologos.infraestructure.mysql.specification;

import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.filters.OdontologoFilter;
import org.springframework.data.jpa.domain.Specification;

public class OdontologoSpecifications {
    public static Specification<OdontologoEntity> withFilter(OdontologoFilter filter) {
        return (root, query, cb) -> {
            var predicates = cb.conjunction();

            var userJoin = root.join("user");

            var especialidadJoin = root.join("especialidadOdontologo");

            if (filter.nombre() != null && !filter.nombre().isBlank()) {
                predicates.getExpressions().add(
                        cb.like(cb.lower(userJoin.get("nombre")), "%" + filter.nombre().toLowerCase() + "%")
                );
            }

            if (filter.email() != null && !filter.email().isBlank()) {
                predicates.getExpressions().add(
                        cb.like(cb.lower(userJoin.get("email")), "%" + filter.email().toLowerCase() + "%")
                );
            }

            if (filter.especialidad() != null && !filter.especialidad().isBlank()) {
                predicates.getExpressions().add(
                        cb.like(cb.lower(especialidadJoin.get("nombre")), "%" + filter.especialidad().toLowerCase() + "%")
                );
            }
            return predicates;
        };
    }
}