package com.app.auth_service.controller;

import com.app.auth_service.dto.UsuarioResponse;
import com.app.auth_service.model.Usuario;
import com.app.auth_service.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Gestion y consulta de perfiles")
public class UsuarioController {

    private final AuthService authService;

    @GetMapping("/me")
    @Operation(summary = "Obtener perfil del usuario autenticado actual")
    public ResponseEntity<UsuarioResponse> obtenerPerfilActual(@AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .oficina(usuario.getOficina())
                .rol(usuario.getRol())
                .build());
    }

    @GetMapping
    @PreAuthorize("hasRole('JEFE_MANTENIMIENTO')")
    @Operation(summary = "Listar todos los usuarios (Solo Jefe de Mantenimiento)")
    public ResponseEntity<List<UsuarioResponse>> listarUsuarios() {
        return ResponseEntity.ok(authService.listarUsuarios());
    }
}