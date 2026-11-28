package edu.itm.FairPlay.repositories;

import edu.itm.FairPlay.models.EquipoJugador;
import edu.itm.FairPlay.models.EquipoJugadorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipoJugadorRepository
        extends JpaRepository<EquipoJugador, EquipoJugadorId> {
}