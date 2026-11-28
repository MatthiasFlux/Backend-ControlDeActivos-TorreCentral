package com.app.mantenimiento_service.dto;

import com.app.mantenimiento_service.model.enums.Prioridad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CrearSolicitudRequest {

    @NotNull(message = "El ID del recurso es obligatorio")
    private Long recursoId;

    @NotBlank(message = "La descripcion de la falla es obligatoria")
    private String descripcion;

    @NotNull(message = "La prioridad es obligatoria")
    private Prioridad prioridad;

    // Si es true, marca inmediatamente el recurso como NO operativo en recursos-service
    private Boolean afectaOperatividad = true;
}