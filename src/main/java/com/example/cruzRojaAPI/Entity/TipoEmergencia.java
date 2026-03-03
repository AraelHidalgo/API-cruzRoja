package com.example.cruzRojaAPI.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.*;


@Entity
@Table(name = "tipo_emergencia")
public class TipoEmergencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @Column(nullable = false)
    private Integer prioridadDefault;

    // Constructor vacío requerido por JPA
    public TipoEmergencia() {
    }

    public TipoEmergencia(Integer id, String nombre, String descripcion, Integer prioridadDefault) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.prioridadDefault = prioridadDefault;
    }
    // getters y setters:
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getPrioridadDefault() {
        return prioridadDefault;
    }

    public void setPrioridadDefault(Integer prioridadDefault) {
        this.prioridadDefault = prioridadDefault;
    }
}