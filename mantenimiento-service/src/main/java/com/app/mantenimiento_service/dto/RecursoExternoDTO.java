package com.app.mantenimiento_service.dto;

import lombok.Data;

@Data
public class RecursoExternoDTO {
    private Long id;
    private String nombre;
    private String tipo;
    private String ubicacion;
    private Boolean operativo;
}