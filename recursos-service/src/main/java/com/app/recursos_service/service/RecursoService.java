package com.app.recursos_service.service;

import com.app.recursos_service.dto.RecursoRequest;
import com.app.recursos_service.model.Recurso;
import com.app.recursos_service.repository.RecursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecursoService {

    private final RecursoRepository recursoRepository;

    public List<Recurso> listarTodos() {
        return recursoRepository.findAll();
    }

    public Recurso obtenerPorId(Long id) {
        return recursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Recurso no encontrado con ID: " + id));
    }

    public Recurso crear(RecursoRequest request) {
        Recurso recurso = Recurso.builder()
                .nombre(request.getNombre())
                .tipo(request.getTipo().toUpperCase())
                .ubicacion(request.getUbicacion())
                .operativo(request.getOperativo() != null ? request.getOperativo() : true)
                .build();
        return recursoRepository.save(recurso);
    }

    public Recurso actualizar(Long id, RecursoRequest request) {
        Recurso recurso = obtenerPorId(id);
        recurso.setNombre(request.getNombre());
        recurso.setTipo(request.getTipo().toUpperCase());
        recurso.setUbicacion(request.getUbicacion());
        if (request.getOperativo() != null) {
            recurso.setOperativo(request.getOperativo());
        }
        return recursoRepository.save(recurso);
    }

    public Recurso cambiarEstadoOperativo(Long id, Boolean operativo) {
        Recurso recurso = obtenerPorId(id);
        recurso.setOperativo(operativo);
        return recursoRepository.save(recurso);
    }

    public void eliminar(Long id) {
        Recurso recurso = obtenerPorId(id);
        recursoRepository.delete(recurso);
    }
}