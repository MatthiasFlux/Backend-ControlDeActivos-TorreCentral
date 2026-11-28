package com.app.mantenimiento_service.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioAutenticado {
    private Long userId;
    private String email;
    private String nombre;
    private String oficina;
    private String rol;
    private String token;
}