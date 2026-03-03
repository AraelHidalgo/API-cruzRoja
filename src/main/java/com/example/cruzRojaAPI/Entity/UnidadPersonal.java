package com.example.cruzRojaAPI.Entity;

import jakarta.persistence.*;


import java.time.LocalDateTime;


@Entity
@Table(name = "unidad_personal")
@IdClass(UnidadPersonalId.class)
public class UnidadPersonal {

    @Id
    @ManyToOne
    @JoinColumn(name = "unidad_id")
    private Unidad unidad;

    @Id
    @ManyToOne
    @JoinColumn(name = "personal_id")
    private Personal personal;

    @Column(nullable = false)
    private LocalDateTime fechaAsignacion;

    // getters y setters

    public Unidad getUnidad() {
        return unidad;
    }

    public void setUnidad(Unidad unidad) {
        this.unidad = unidad;
    }

    public Personal getPersonal() {
        return personal;
    }

    public void setPersonal(Personal personal) {
        this.personal = personal;
    }

    public LocalDateTime getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDateTime fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }
}


