package com.app.recursos_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EstadoRecursoRequest {

    @NotNull(message = "El estado operativo es obligatorio")
    private Boolean operativo;
}