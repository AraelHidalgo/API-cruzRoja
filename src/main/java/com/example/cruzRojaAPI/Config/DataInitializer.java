package com.example.cruzRojaAPI.Config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import com.example.cruzRojaAPI.Entity.*;
import com.example.cruzRojaAPI.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EmergenciaRepository emergenciaRepository;
    
    @Autowired
    private TipoEmergenciaRepository tipoEmergenciaRepository;
    
    @Autowired
    private EstadoEmergenciaRepository estadoEmergenciaRepository;

    @Override
    public void run(String... args) throws Exception {
        if (tipoEmergenciaRepository.count() == 0) {
            // Crear tipos de emergencia
            TipoEmergencia tipoIncendio = new TipoEmergencia();
            tipoIncendio.setNombre("Incendio");
            tipoIncendio.setDescripcion("Emergencia por incendio");
            tipoIncendio.setPrioridadDefault(1);
            tipoEmergenciaRepository.save(tipoIncendio);
            
            TipoEmergencia tipoAccidente = new TipoEmergencia();
            tipoAccidente.setNombre("Accidente");
            tipoAccidente.setDescripcion("Emergencia por accidente");
            tipoAccidente.setPrioridadDefault(2);
            tipoEmergenciaRepository.save(tipoAccidente);
        }
        
        if (estadoEmergenciaRepository.count() == 0) {
            // Crear estados de emergencia
            EstadoEmergencia estadoAbierta = new EstadoEmergencia();
            estadoAbierta.setNombre("Abierta");
            estadoEmergenciaRepository.save(estadoAbierta);
            
            EstadoEmergencia estadoCerrada = new EstadoEmergencia();
            estadoCerrada.setNombre("Cerrada");
            estadoEmergenciaRepository.save(estadoCerrada);
        }
        
        if (emergenciaRepository.count() == 0) {
            // Crear emergencia de prueba
            TipoEmergencia tipo = tipoEmergenciaRepository.findAll().get(0);
            EstadoEmergencia estado = estadoEmergenciaRepository.findAll().get(0);
            
            Emergencia emergencia = new Emergencia();
            emergencia.setLatitud(40.7128);
            emergencia.setLongitud(-74.0060);
            emergencia.setDescripcion("Emergencia de prueba");
            emergencia.setFechaHoraReporte(LocalDateTime.now());
            emergencia.setNivelPrioridad(1);
            emergencia.setTipoEmergencia(tipo);
            emergencia.setEstado(estado);
            
            emergenciaRepository.save(emergencia);
            System.out.println("✅ Datos iniciales cargados");
        }
    }
}
