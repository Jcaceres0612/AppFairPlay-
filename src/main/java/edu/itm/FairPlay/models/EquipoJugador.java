package edu.itm.FairPlay.models;

import jakarta.persistence.*;

@Entity

@Table(name = "EquipoJugador")

public class EquipoJugador {

    @EmbeddedId

    private EquipoJugadorId id;

    @MapsId("idEquipo")

    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "idEquipo", nullable = false)

    private Equipo equipo;

    @MapsId("idJugador")

    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "idJugador", nullable = false)

    private Jugador jugador;

    public EquipoJugador() {

    }

    public EquipoJugadorId getId() {

        return id;

    }

    public void setId(EquipoJugadorId id) {

        this.id = id;

    }

    public Equipo getEquipo() {

        return equipo;

    }

    public void setEquipo(Equipo equipo) {

        this.equipo = equipo;

    }

    public Jugador getJugador() {

        return jugador;

    }

    public void setJugador(Jugador jugador) {

        this.jugador = jugador;

    }

}
