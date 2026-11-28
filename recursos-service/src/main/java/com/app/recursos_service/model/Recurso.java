package com.app.recursos_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recurso")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recurso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String tipo; // Ej: ELEVADOR, ILUMINACION, CLIMATIZACION, ACCESOS

    @Column(nullable = false)
    private String ubicacion; // Ej: Hall Central - Piso 1

    @Builder.Default
    @Column(nullable = false)
    private Boolean operativo = true;
}