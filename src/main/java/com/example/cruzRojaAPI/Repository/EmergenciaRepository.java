package com.example.cruzRojaAPI.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.cruzRojaAPI.Entity.Emergencia;

import java.util.UUID;

public interface EmergenciaRepository extends JpaRepository<Emergencia, UUID>{

}