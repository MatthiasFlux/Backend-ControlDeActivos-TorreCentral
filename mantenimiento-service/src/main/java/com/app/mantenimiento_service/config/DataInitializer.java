package com.app.mantenimiento_service.config;

import com.app.mantenimiento_service.model.SolicitudMantenimiento;
import com.app.mantenimiento_service.model.enums.EstadoSolicitud;
import com.app.mantenimiento_service.model.enums.Prioridad;
import com.app.mantenimiento_service.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final SolicitudRepository solicitudRepository;

    @Override
    public void run(String... args) {
        if (solicitudRepository.count() == 0) {
            List<SolicitudMantenimiento> solicitudesIniciales = List.of(
                    SolicitudMantenimiento.builder()
                            .recursoId(1L)
                            .recursoNombre("Ascensor Panorámico Norte")
                            .solicitanteId(2L)
                            .solicitanteNombre("María González")
                            .solicitanteEmail("arrendatario@torrecentral.cl")
                            .oficina("Oficina 402")
                            .descripcion("Las puertas tardan demasiado en cerrar y generan un ruido metálico al llegar al piso 4.")
                            .prioridad(Prioridad.CRITICA)
                            .estado(EstadoSolicitud.PENDIENTE)
                            .build(),

                    SolicitudMantenimiento.builder()
                            .recursoId(4L)
                            .recursoNombre("Unidad Central Aire Acondicionado")
                            .solicitanteId(2L)
                            .solicitanteNombre("María González")
                            .solicitanteEmail("arrendatario@torrecentral.cl")
                            .oficina("Oficina 402")
                            .descripcion("Baja potencia de enfriamiento en el sector norte durante las horas de mayor calor.")
                            .prioridad(Prioridad.ALTA)
                            .estado(EstadoSolicitud.EN_PROCESO)
                            .tecnicoAsignado("Carlos Mendoza")
                            .build(),

                    SolicitudMantenimiento.builder()
                            .recursoId(5L)
                            .recursoNombre("Barrera Vehicular Subterráneo")
                            .solicitanteId(2L)
                            .solicitanteNombre("María González")
                            .solicitanteEmail("arrendatario@torrecentral.cl")
                            .oficina("Oficina 402")
                            .descripcion("El sensor de apertura automática no detecta correctamente las tarjetas de acceso.")
                            .prioridad(Prioridad.MEDIA)
                            .estado(EstadoSolicitud.RESUELTA)
                            .tecnicoAsignado("Roberto Silva")
                            .observacionesResolucion("Se recalibró el lector RFID y se limpió el sensor óptico de la barrera.")
                            .build()
            );

            solicitudRepository.saveAll(solicitudesIniciales);
        }
    }
}