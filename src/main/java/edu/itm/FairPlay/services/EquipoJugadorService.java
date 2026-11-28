package edu.itm.FairPlay.services;

import edu.itm.FairPlay.dto.EquipoJugadorDto;

import edu.itm.FairPlay.exceptions.RecursoNoEncontradoException;

import edu.itm.FairPlay.models.Equipo;

import edu.itm.FairPlay.models.EquipoJugador;

import edu.itm.FairPlay.models.EquipoJugadorId;

import edu.itm.FairPlay.models.Jugador;

import edu.itm.FairPlay.repositories.EquipoJugadorRepository;

import edu.itm.FairPlay.repositories.JugadorJpaRepository;

import jakarta.persistence.EntityManager;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service

public class EquipoJugadorService implements IEquipoJugadorService {

    private final EquipoJugadorRepository equipoJugadorRepository;

    private final JugadorJpaRepository jugadorRepository;

    private final EntityManager entityManager;

    public EquipoJugadorService(

            EquipoJugadorRepository equipoJugadorRepository,

            JugadorJpaRepository jugadorRepository,

            EntityManager entityManager) {

        this.equipoJugadorRepository = equipoJugadorRepository;

        this.jugadorRepository = jugadorRepository;

        this.entityManager = entityManager;

    }

    @Override

    @Transactional(readOnly = true)

    public List<EquipoJugadorDto> listarEquiposJugadores() {

        return equipoJugadorRepository.findAll().stream()

                .map(asociacion -> new EquipoJugadorDto(

                        asociacion.getId().getIdEquipo(),

                        asociacion.getId().getIdJugador()))

                .toList();

    }

    @Override

    @Transactional

    public void asociarJugadorAEquipo(EquipoJugadorDto dto) {

        if (dto.equipoId() == null || dto.jugadorId() == null

                || dto.equipoId() <= 0 || dto.jugadorId() <= 0) {

            throw new IllegalArgumentException(

                    "Los IDs del equipo y del jugador deben ser positivos.");

        }

        Equipo equipo = entityManager.find(Equipo.class, dto.equipoId());

        if (equipo == null) {

            throw new RecursoNoEncontradoException(

                    "No existe el equipo con ID " + dto.equipoId());

        }

        Jugador jugador = jugadorRepository.findById(dto.jugadorId())

                .orElseThrow(() -> new RecursoNoEncontradoException(

                        "No existe el jugador con ID " + dto.jugadorId()));

        EquipoJugadorId id = new EquipoJugadorId(dto.equipoId(), dto.jugadorId());

        if (equipoJugadorRepository.existsById(id)) {

            throw new IllegalArgumentException(

                    "El jugador ya está asociado a ese equipo.");

        }

        EquipoJugador asociacion = new EquipoJugador();

        asociacion.setId(id);

        asociacion.setEquipo(equipo);

        asociacion.setJugador(jugador);

        equipoJugadorRepository.save(asociacion);

    }

    @Override

    @Transactional

    public void desasociarJugadorDeEquipo(Integer equipoId, Integer jugadorId) {

        EquipoJugadorId id = new EquipoJugadorId(equipoId, jugadorId);

        if (!equipoJugadorRepository.existsById(id)) {

            throw new RecursoNoEncontradoException(

                    "No existe esa asociación equipo-jugador.");

        }

        equipoJugadorRepository.deleteById(id);

    }

}
