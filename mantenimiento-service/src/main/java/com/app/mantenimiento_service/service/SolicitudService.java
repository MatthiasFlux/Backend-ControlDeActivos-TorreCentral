package com.app.mantenimiento_service.service;

import com.app.mantenimiento_service.dto.AsignarTecnicoRequest;
import com.app.mantenimiento_service.dto.CrearSolicitudRequest;
import com.app.mantenimiento_service.dto.RecursoExternoDTO;
import com.app.mantenimiento_service.dto.ResolverSolicitudRequest;
import com.app.mantenimiento_service.model.SolicitudMantenimiento;
import com.app.mantenimiento_service.model.enums.EstadoSolicitud;
import com.app.mantenimiento_service.repository.SolicitudRepository;
import com.app.mantenimiento_service.security.UsuarioAutenticado;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final RecursosClientService recursosClientService;

    public List<SolicitudMantenimiento> listarSolicitudes(UsuarioAutenticado usuario) {
        if ("JEFE_MANTENIMIENTO".equals(usuario.getRol())) {
            return solicitudRepository.findAllByOrderByFechaCreacionDesc();
        }
        return solicitudRepository.findBySolicitanteEmailOrderByFechaCreacionDesc(usuario.getEmail());
    }

    public SolicitudMantenimiento obtenerPorId(Long id, UsuarioAutenticado usuario) {
        SolicitudMantenimiento solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Solicitud no encontrada con ID: " + id));

        if (!"JEFE_MANTENIMIENTO".equals(usuario.getRol())
                && !solicitud.getSolicitanteEmail().equals(usuario.getEmail())) {
            throw new IllegalStateException("No tienes acceso a esta solicitud");
        }
        return solicitud;
    }

    public SolicitudMantenimiento crearSolicitud(CrearSolicitudRequest request, UsuarioAutenticado usuario) {
        // 1. Validar que el recurso existe en recursos-service
        RecursoExternoDTO recurso = recursosClientService.obtenerRecurso(request.getRecursoId(), usuario.getToken());

        // 2. Guardar la solicitud
        SolicitudMantenimiento solicitud = SolicitudMantenimiento.builder()
                .recursoId(recurso.getId())
                .recursoNombre(recurso.getNombre())
                .solicitanteId(usuario.getUserId())
                .solicitanteNombre(usuario.getNombre())
                .solicitanteEmail(usuario.getEmail())
                .oficina(usuario.getOficina())
                .descripcion(request.getDescripcion())
                .prioridad(request.getPrioridad())
                .estado(EstadoSolicitud.PENDIENTE)
                .build();

        SolicitudMantenimiento guardada = solicitudRepository.save(solicitud);

        // 3. Si la falla deja inoperativo el activo, actualizar recursos-service automáticamente
        if (Boolean.TRUE.equals(request.getAfectaOperatividad())) {
            recursosClientService.actualizarEstadoOperativo(recurso.getId(), false, usuario.getToken());
        }

        return guardada;
    }

    public SolicitudMantenimiento asignarTecnico(Long id, AsignarTecnicoRequest request) {
        SolicitudMantenimiento solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Solicitud no encontrada con ID: " + id));

        if (solicitud.getEstado() == EstadoSolicitud.RESUELTA) {
            throw new IllegalStateException("No se puede reasignar una solicitud que ya fue resuelta");
        }

        solicitud.setTecnicoAsignado(request.getTecnicoAsignado());
        solicitud.setEstado(EstadoSolicitud.EN_PROCESO);
        return solicitudRepository.save(solicitud);
    }

    public SolicitudMantenimiento resolverSolicitud(Long id, ResolverSolicitudRequest request, UsuarioAutenticado usuario) {
        SolicitudMantenimiento solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Solicitud no encontrada con ID: " + id));

        if (solicitud.getEstado() == EstadoSolicitud.RESUELTA) {
            throw new IllegalStateException("La solicitud ya se encuentra resuelta");
        }

        solicitud.setObservacionesResolucion(request.getObservacionesResolucion());
        solicitud.setEstado(EstadoSolicitud.RESUELTA);
        SolicitudMantenimiento resuelta = solicitudRepository.save(solicitud);

        // Verificar si quedan otras fallas abiertas sobre el mismo recurso antes de marcarlo operativo
        boolean quedanFallasAbiertas = solicitudRepository.existsByRecursoIdAndEstadoNot(
                solicitud.getRecursoId(),
                EstadoSolicitud.RESUELTA
        );

        if (!quedanFallasAbiertas) {
            recursosClientService.actualizarEstadoOperativo(solicitud.getRecursoId(), true, usuario.getToken());
        }

        return resuelta;
    }
}