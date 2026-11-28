package com.app.auth_service.service;

import com.app.auth_service.dto.AuthResponse;
import com.app.auth_service.dto.LoginRequest;
import com.app.auth_service.dto.RegisterRequest;
import com.app.auth_service.dto.UsuarioResponse;
import com.app.auth_service.model.Usuario;
import com.app.auth_service.model.enums.Rol;
import com.app.auth_service.repository.UsuarioRepository;
import com.app.auth_service.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("El correo ya está registrado en Torre Central");
        }

        if (request.getRol() == Rol.ARRENDATARIO && (request.getOficina() == null || request.getOficina().isBlank())) {
            throw new IllegalArgumentException("Un arrendatario debe indicar su oficina");
        }

        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .oficina(request.getRol() == Rol.JEFE_MANTENIMIENTO ? "Administración Central" : request.getOficina())
                .rol(request.getRol())
                .build();

        Usuario guardado = usuarioRepository.save(usuario);
        String jwtToken = jwtService.generateToken(guardado);

        return AuthResponse.builder()
                .token(jwtToken)
                .id(guardado.getId())
                .nombre(guardado.getNombre())
                .email(guardado.getEmail())
                .oficina(guardado.getOficina())
                .rol(guardado.getRol())
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales inválidas"));

        String jwtToken = jwtService.generateToken(usuario);

        return AuthResponse.builder()
                .token(jwtToken)
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .oficina(usuario.getOficina())
                .rol(usuario.getRol())
                .build();
    }

    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(u -> UsuarioResponse.builder()
                        .id(u.getId())
                        .nombre(u.getNombre())
                        .email(u.getEmail())
                        .oficina(u.getOficina())
                        .rol(u.getRol())
                        .build())
                .toList();
    }
}