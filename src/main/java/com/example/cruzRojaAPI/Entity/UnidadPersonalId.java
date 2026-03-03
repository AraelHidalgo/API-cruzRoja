package com.example.cruzRojaAPI.Entity;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class UnidadPersonalId implements Serializable {

    private UUID unidad;
    private UUID personal;

    public UnidadPersonalId() {}

    public UnidadPersonalId(UUID unidad, UUID personal) {
        this.unidad = unidad;
        this.personal = personal;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UnidadPersonalId)) return false;
        UnidadPersonalId that = (UnidadPersonalId) o;
        return Objects.equals(unidad, that.unidad) &&
                Objects.equals(personal, that.personal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(unidad, personal);
    }
}
