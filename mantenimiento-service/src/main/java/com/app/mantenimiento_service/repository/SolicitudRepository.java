package com.app.mantenimiento_service.repository;

import com.app.mantenimiento_service.model.SolicitudMantenimiento;
import com.app.mantenimiento_service.model.enums.EstadoSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitudRepository extends JpaRepository<SolicitudMantenimiento, Long> {
    List<SolicitudMantenimiento> findBySolicitanteEmailOrderByFechaCreacionDesc(String solicitanteEmail);
    List<SolicitudMantenimiento> findAllByOrderByFechaCreacionDesc();
    boolean existsByRecursoIdAndEstadoNot(Long recursoId, EstadoSolicitud estado);
}