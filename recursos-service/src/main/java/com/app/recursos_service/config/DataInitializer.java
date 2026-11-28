package com.app.recursos_service.config;

import com.app.recursos_service.model.Recurso;
import com.app.recursos_service.repository.RecursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RecursoRepository recursoRepository;

    @Override
    public void run(String... args) {
        if (recursoRepository.count() == 0) {
            recursoRepository.saveAll(List.of(
                    Recurso.builder().nombre("Ascensor Panorámico Norte").tipo("ELEVADOR").ubicacion("Hall Central - Torre A").operativo(true).build(),
                    Recurso.builder().nombre("Ascensor de Servicio Sur").tipo("ELEVADOR").ubicacion("Pasillo Técnico - Piso 1 al 12").operativo(true).build(),
                    Recurso.builder().nombre("Panel Iluminación LED Pasillo").tipo("ILUMINACION").ubicacion("Piso 5 - Ala Oeste").operativo(true).build(),
                    Recurso.builder().nombre("Unidad Central Aire Acondicionado").tipo("CLIMATIZACION").ubicacion("Azotea - Sector Norte").operativo(true).build(),
                    Recurso.builder().nombre("Barrera Vehicular Subterráneo").tipo("ACCESOS").ubicacion("Estacionamiento Nivel -1").operativo(true).build()
            ));
        }
    }
}