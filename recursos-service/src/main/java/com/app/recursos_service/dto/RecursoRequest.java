package com.app.recursos_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RecursoRequest {

    @NotBlank(message = "El nombre del recurso es obligatorio")
    private String nombre;

    @NotBlank(message = "El tipo de recurso es obligatorio")
    private String tipo;

    @NotBlank(message = "La ubicacion es obligatoria")
    private String ubicacion;

    private Boolean operativo = true;
}