package com.app.mantenimiento_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AsignarTecnicoRequest {

    @NotBlank(message = "El nombre del tecnico es obligatorio")
    private String tecnicoAsignado;
}