package com.app.recursos_service.repository;

import com.app.recursos_service.model.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecursoRepository extends JpaRepository<Recurso, Long> {
    List<Recurso> findByOperativo(Boolean operativo);
}