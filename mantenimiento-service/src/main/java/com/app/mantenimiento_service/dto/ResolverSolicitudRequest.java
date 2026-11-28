package com.app.mantenimiento_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ResolverSolicitudRequest {

    @NotBlank(message = "Las observaciones de resolución son obligatorias")
    private String observacionesResolucion;
}