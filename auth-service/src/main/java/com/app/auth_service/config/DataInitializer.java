package com.app.auth_service.config;

import com.app.auth_service.model.Usuario;
import com.app.auth_service.model.enums.Rol;
import com.app.auth_service.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!usuarioRepository.existsByEmail("jefe@torrecentral.cl")) {
            usuarioRepository.save(Usuario.builder()
                    .nombre("Carlos Mendoza")
                    .email("jefe@torrecentral.cl")
                    .password(passwordEncoder.encode("123456"))
                    .oficina("Administración Central")
                    .rol(Rol.JEFE_MANTENIMIENTO)
                    .build());
        }

        if (!usuarioRepository.existsByEmail("arrendatario@torrecentral.cl")) {
            usuarioRepository.save(Usuario.builder()
                    .nombre("Laura Gómez")
                    .email("arrendatario@torrecentral.cl")
                    .password(passwordEncoder.encode("123456"))
                    .oficina("Piso 5 - Oficina 504")
                    .rol(Rol.ARRENDATARIO)
                    .build());
        }
    }
}