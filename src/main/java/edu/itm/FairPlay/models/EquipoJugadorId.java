package edu.itm.FairPlay.models;

import jakarta.persistence.Column;

import jakarta.persistence.Embeddable;

import java.io.Serializable;

import java.util.Objects;

@Embeddable

public class EquipoJugadorId implements Serializable {

    @Column(name = "idEquipo")

    private Integer idEquipo;

    @Column(name = "idJugador")

    private Integer idJugador;

    public EquipoJugadorId() {

    }

    public EquipoJugadorId(Integer idEquipo, Integer idJugador) {

        this.idEquipo = idEquipo;

        this.idJugador = idJugador;

    }

    public Integer getIdEquipo() {

        return idEquipo;

    }

    public void setIdEquipo(Integer idEquipo) {

        this.idEquipo = idEquipo;

    }

    public Integer getIdJugador() {

        return idJugador;

    }

    public void setIdJugador(Integer idJugador) {

        this.idJugador = idJugador;

    }

    @Override

    public boolean equals(Object other) {

        if (this == other) return true;

        if (!(other instanceof EquipoJugadorId that)) return false;

        return Objects.equals(idEquipo, that.idEquipo)
                && Objects.equals(idJugador, that.idJugador);

    }

    @Override

    public int hashCode() {

        return Objects.hash(idEquipo, idJugador);

    }

}
