package edu.itm.FairPlay.controllers;

import edu.itm.FairPlay.dto.EquipoJugadorDto;
import edu.itm.FairPlay.exceptions.RecursoNoEncontradoException;
import edu.itm.FairPlay.services.IEquipoJugadorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipo-jugadores")
public class EquipoJugadorController implements IEquipoJugadorController {

    private final IEquipoJugadorService equipoJugadorService;

    public EquipoJugadorController(IEquipoJugadorService equipoJugadorService) {
        this.equipoJugadorService = equipoJugadorService;
    }

    @Override
    @GetMapping
    public ResponseEntity<List<EquipoJugadorDto>> listarEquiposJugadores() {
        return ResponseEntity.ok(equipoJugadorService.listarEquiposJugadores());
    }

    @Override
    @PostMapping
    public ResponseEntity<?> asociarJugadorAEquipo(
            @RequestBody EquipoJugadorDto asociacion) {
        try {
            equipoJugadorService.asociarJugadorAEquipo(asociacion);
            return ResponseEntity.status(HttpStatus.CREATED).body(asociacion);
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Override
    @DeleteMapping("/{equipoId}/{jugadorId}")
    public ResponseEntity<?> desasociarJugadorDeEquipo(
            @PathVariable Integer equipoId,
            @PathVariable Integer jugadorId) {
        try {
            equipoJugadorService.desasociarJugadorDeEquipo(equipoId, jugadorId);
            return ResponseEntity.noContent().build();
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
