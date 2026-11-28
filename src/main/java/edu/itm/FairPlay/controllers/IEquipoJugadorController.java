package edu.itm.FairPlay.controllers;

import edu.itm.FairPlay.dto.EquipoJugadorDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Tag(name = "Equipos - Jugadores",
        description = "Manejo de la asignación de jugadores a los equipos")
public interface IEquipoJugadorController {

    @Operation(summary = "Ver todas las asociaciones")
    ResponseEntity<List<EquipoJugadorDto>> listarEquiposJugadores();

    @Operation(summary = "Asociar jugador a equipo")
    ResponseEntity<?> asociarJugadorAEquipo(
            @RequestBody EquipoJugadorDto asociacion);

    @Operation(summary = "Desasociar jugador de equipo")
    ResponseEntity<?> desasociarJugadorDeEquipo(
            @PathVariable Integer equipoId,
            @PathVariable Integer jugadorId);
}