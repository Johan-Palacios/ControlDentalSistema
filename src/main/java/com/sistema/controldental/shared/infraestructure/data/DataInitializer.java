package com.sistema.controldental.shared.infraestructure.data;

import com.sistema.controldental.odontologos.domain.model.EspecialidadOdontologo;
import com.sistema.controldental.odontologos.usecase.especialidad.IEspecialidadOdontologoInteractor;
import com.sistema.controldental.pacientes.domain.model.EstadoCivil;
import com.sistema.controldental.pacientes.domain.repository.IEstadoCivilPort;
import com.sistema.controldental.pacientes.usecase.estadocivil.IEstadoCivilInteractor;
import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.usecase.estadoreservacion.IEstadoReservacionInteractor;
import com.sistema.controldental.security.domain.model.EstadoUsuario;
import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.usecase.users.IUserInteractor;
import com.sistema.controldental.security.usecase.users.estados.IEstadosInteractor;
import com.sistema.controldental.security.usecase.users.roles.IRolesInteractor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final IRolesInteractor rolesInteractor;
    private final IEstadosInteractor estadosInteractor;
    private final IUserInteractor  userInteractor;
    private final AdminProperties adminProperties;
    private final IEstadoCivilInteractor estadoCivilInteractor;
    private final IEspecialidadOdontologoInteractor especialidadOdontologoInteractor;
    private final IEstadoReservacionInteractor estadoReservacionInteractor;
    @Override
    public void run(String... args) throws Exception {
        if (rolesInteractor.count() == 0) {
            List.of(
                    Map.entry("ADMIN", "Administrador"),
                    Map.entry("PACIENTE", "Paciente"),
                    Map.entry("ODONTOLOGO", "Odontologo"),
                    Map.entry("RECEPCIONISTA", "Recepcionista")
            ).forEach(entry -> rolesInteractor.save(
                    Roles.builder()
                            .nombre(entry.getKey())
                            .descripcion(entry.getValue())
                            .build()
            ));
        }
        if (estadosInteractor.count() == 0) {
            Stream.of(
                    "ACTIVO",
                    "INACTIVO",
                    "ARCHIVADO",
                    "BLOQUEADO",
                    "PENDIENTE",
                    "EXPIRADO"
            ).forEach(nombre -> estadosInteractor.save(
                    EstadoUsuario.builder()
                            .descripcion(nombre)
                            .build()
            ));
        }

        if (userInteractor.count() == 0) {
            User user = User.builder()
                    .nombre("Administrador")
                    .email(adminProperties.getEmail())
                    .hashPassword(adminProperties.getPassword())
                    .imagen("")
                    .build();
            userInteractor.saveUser(user, "ACTIVO", "ADMIN");
        }

        if (estadoCivilInteractor.count() == 0) {
            Stream.of(
                    "CASADO",
                    "SOLTERO"
            ).forEach(nombre -> estadoCivilInteractor.save(
                    EstadoCivil.builder()
                            .nombre(nombre)
                            .build()
            ));
        }

        if (especialidadOdontologoInteractor.count() == 0) {
            EspecialidadOdontologo especialidad = EspecialidadOdontologo.builder()
                    .nombre("NINGUNO")
                    .build();
            especialidadOdontologoInteractor.save(especialidad);
        }


        if (estadoReservacionInteractor.count() == 0) {
            Stream.of("PENDIENTE",
                    "CONFIRMADA",
                    "REPROGRAMADA",
                    "EN_CURSO",
                    "COMPLETADA",
                    "CANCELADA",
                    "NO_ASISTIO"
            ).forEach(nombre -> estadoReservacionInteractor.save(
                    EstadoReservacion.builder()
                            .nombre(nombre)
                            .build()
            ));
        }

    }
}