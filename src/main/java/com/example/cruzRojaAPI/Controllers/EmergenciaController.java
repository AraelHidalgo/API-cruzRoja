package com.example.cruzRojaAPI.Controllers;


import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

import com.example.cruzRojaAPI.Entity.Emergencia;
import com.example.cruzRojaAPI.Service.EmergenciaService;

@RestController
@RequestMapping("/api/emergencias")
@CrossOrigin(origins = "*")
public class EmergenciaController {

    private final EmergenciaService service;

    public EmergenciaController(EmergenciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Emergencia> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Emergencia obtener(@PathVariable UUID id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    public Emergencia crear(@RequestBody Emergencia emergencia) {
        return service.crear(emergencia);
    }
}