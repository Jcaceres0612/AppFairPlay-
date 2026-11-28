package edu.itm.FairPlay.services;

import edu.itm.FairPlay.dto.EquipoJugadorDto;

import java.util.List;

public interface IEquipoJugadorService {

    List<EquipoJugadorDto> listarEquiposJugadores();

    void asociarJugadorAEquipo(EquipoJugadorDto asociacion);

    void desasociarJugadorDeEquipo(Integer equipoId, Integer jugadorId);

}
