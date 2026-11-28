package com.app.mantenimiento_service.controller;

import com.app.mantenimiento_service.dto.AsignarTecnicoRequest;
import com.app.mantenimiento_service.dto.CrearSolicitudRequest;
import com.app.mantenimiento_service.dto.ResolverSolicitudRequest;
import com.app.mantenimiento_service.model.SolicitudMantenimiento;
import com.app.mantenimiento_service.security.UsuarioAutenticado;
import com.app.mantenimiento_service.service.SolicitudService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/solicitudes")
@RequiredArgsConstructor
@Tag(name = "Solicitudes de Mantenimiento", description = "Gestion de tickets, asignacion de tecnicos y sincronizacion con recursos")
public class SolicitudController {

    private final SolicitudService solicitudService;

    @GetMapping
    @Operation(summary = "Listar solicitudes (Arrendatario ve las suyas; Jefe de Mantenimiento ve todas)")
    public ResponseEntity<List<SolicitudMantenimiento>> listar(@AuthenticationPrincipal UsuarioAutenticado usuario) {
        return ResponseEntity.ok(solicitudService.listarSolicitudes(usuario));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de una solicitud por ID")
    public ResponseEntity<SolicitudMantenimiento> obtenerPorId(
            @PathVariable Long id,
            @AuthenticationPrincipal UsuarioAutenticado usuario) {
        return ResponseEntity.ok(solicitudService.obtenerPorId(id, usuario));
    }

    @PostMapping
    @Operation(summary = "Crear nueva solicitud de mantenimiento")
    public ResponseEntity<SolicitudMantenimiento> crear(
            @Valid @RequestBody CrearSolicitudRequest request,
            @AuthenticationPrincipal UsuarioAutenticado usuario) {
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitudService.crearSolicitud(request, usuario));
    }

    @PatchMapping("/{id}/asignar")
    @PreAuthorize("hasRole('JEFE_MANTENIMIENTO')")
    @Operation(summary = "Asignar tecnico y pasar solicitud a EN_PROCESO (Solo Jefe de Mantenimiento)")
    public ResponseEntity<SolicitudMantenimiento> asignarTecnico(
            @PathVariable Long id,
            @Valid @RequestBody AsignarTecnicoRequest request) {
        return ResponseEntity.ok(solicitudService.asignarTecnico(id, request));
    }

    @PatchMapping("/{id}/resolver")
    @PreAuthorize("hasRole('JEFE_MANTENIMIENTO')")
    @Operation(summary = "Resolver solicitud y restaurar operatividad del recurso (Solo Jefe de Mantenimiento)")
    public ResponseEntity<SolicitudMantenimiento> resolver(
            @PathVariable Long id,
            @Valid @RequestBody ResolverSolicitudRequest request,
            @AuthenticationPrincipal UsuarioAutenticado usuario) {
        return ResponseEntity.ok(solicitudService.resolverSolicitud(id, request, usuario));
    }
}