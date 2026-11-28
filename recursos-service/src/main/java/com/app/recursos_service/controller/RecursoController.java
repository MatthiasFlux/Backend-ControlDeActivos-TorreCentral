package com.app.recursos_service.controller;

import com.app.recursos_service.dto.EstadoRecursoRequest;
import com.app.recursos_service.dto.RecursoRequest;
import com.app.recursos_service.model.Recurso;
import com.app.recursos_service.service.RecursoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/recursos")
@RequiredArgsConstructor
@Tag(name = "Recursos del Edificio", description = "Catalogo y estado operativo de los activos de Torre Central")
public class RecursoController {

    private final RecursoService recursoService;

    @GetMapping
    @Operation(summary = "Listar todos los recursos del edificio")
    public ResponseEntity<List<Recurso>> listarRecursos() {
        return ResponseEntity.ok(recursoService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de un recurso por ID")
    public ResponseEntity<Recurso> obtenerRecurso(@PathVariable Long id) {
        return ResponseEntity.ok(recursoService.obtenerPorId(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('JEFE_MANTENIMIENTO')")
    @Operation(summary = "Registrar un nuevo recurso (Solo Jefe de Mantenimiento)")
    public ResponseEntity<Recurso> crearRecurso(@Valid @RequestBody RecursoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(recursoService.crear(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('JEFE_MANTENIMIENTO')")
    @Operation(summary = "Actualizar datos de un recurso (Solo Jefe de Mantenimiento)")
    public ResponseEntity<Recurso> actualizarRecurso(@PathVariable Long id, @Valid @RequestBody RecursoRequest request) {
        return ResponseEntity.ok(recursoService.actualizar(id, request));
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Actualizar estado operativo del recurso (usado por Jefe y Mantenimiento Service)")
    public ResponseEntity<Recurso> cambiarEstado(@PathVariable Long id, @Valid @RequestBody EstadoRecursoRequest request) {
        return ResponseEntity.ok(recursoService.cambiarEstadoOperativo(id, request.getOperativo()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('JEFE_MANTENIMIENTO')")
    @Operation(summary = "Eliminar un recurso (Solo Jefe de Mantenimiento)")
    public ResponseEntity<Void> eliminarRecurso(@PathVariable Long id) {
        recursoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}