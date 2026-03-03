package com.example.cruzRojaAPI.Service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

import com.example.cruzRojaAPI.Entity.Emergencia;
import com.example.cruzRojaAPI.Repository.EmergenciaRepository;

@Service
public class EmergenciaService {

    private final EmergenciaRepository repository;

    public EmergenciaService(EmergenciaRepository repository) {
        this.repository = repository;
    }

    public List<Emergencia> listar() {
        return repository.findAll();
    }

    public Emergencia crear(Emergencia emergencia) {
        emergencia.setFechaHoraReporte(java.time.LocalDateTime.now());
        return repository.save(emergencia);
    }

    public Emergencia obtenerPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emergencia no encontrada"));
    }
}