package com.dam.service;

import com.dam.dao.*;
import com.dam.model.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/*** Esta clase orquesta toda la simulación de la temporada.
 * @author Jorge Gomez
 */
public class SimulacionService {

    private static final Logger logger = LogManager.getLogger(SimulacionService.class);

    private final EquipoDAO equipoDAO = new EquipoDAO();
    private final PartidoDAO partidoDAO = new PartidoDAO();
    private final TemporadaDAO temporadaDAO = new TemporadaDAO();
    private final ClasificacionService clasificacionService = new ClasificacionService();
    private final Random random = new Random();

    /**
     * Genera todos los partidos de la temporada (Ida y Vuelta).
     */
    public void generarCalendario(Temporada temporada) {
        logger.info("Generando calendario para la temporada " + temporada.getAnio());

        List<Equipo> equipos = equipoDAO.listarTodos();
        int numEquipos = equipos.size();


        if (numEquipos % 2 != 0) {
            logger.error("El número de equipos debe ser par para este algoritmo simple.");
            return;
        }

        int numJornadas = (numEquipos - 1) * 2; // Ida y Vuelta
        int partidosPorJornada = numEquipos / 2;
        // Algoritmo de rotación (Round Robin)
        // Copiamos la lista para rotarla sin afectar la original en BD
        List<Equipo> rotacion = new ArrayList<>(equipos);
        // Sacamos el primero, ese se queda fijo, los demás rotan
        Equipo fijo = rotacion.remove(0);

        for (int dia = 0; dia < numEquipos - 1; dia++) {
            // IDA
            crearJornada(dia + 1, fijo, rotacion, temporada, true);
            // VUELTA
            crearJornada(dia + 1 + (numEquipos - 1), fijo, rotacion, temporada, false);
            // Rotar la lista (El último pasa al principio)
            Collections.rotate(rotacion, 1);
        }

        logger.info("Calendario generado correctamente (" + numJornadas + " jornadas).");

    }

    private void crearJornada(int numJornada, Equipo fijo, List<Equipo> rotacion, Temporada temporada, boolean esIda) {
        int numPartidos = (rotacion.size() + 1) / 2;

        // Partido del equipo fijo
        Equipo local = esIda ? fijo : rotacion.get(rotacion.size() - 1);
        Equipo visitante = esIda ? rotacion.get(rotacion.size() - 1) : fijo;

        guardarPartido(numJornada, local, visitante, temporada);

        // El resto de partidos de la rotación
        for (int i = 0; i < numPartidos - 1; i++) {
            int idx1 = i;
            int idx2 = rotacion.size() - 2 - i;

            local = esIda ? rotacion.get(idx1) : rotacion.get(idx2);
            visitante = esIda ? rotacion.get(idx2) : rotacion.get(idx1);

            guardarPartido(numJornada, local, visitante, temporada);
        }
    }

    private void guardarPartido(int jornada, Equipo local, Equipo visitante, Temporada temporada) {
        Partido p = new Partido();
        p.setJornada(jornada);
        p.setEquipoLocal(local);
        p.setEquipoVisitante(visitante);
        p.setTemporada(temporada);
        p.setJugado(false);
        p.setFechaPartido(LocalDate.of(temporada.getAnio(), 9, 1).plusWeeks(jornada));

        partidoDAO.guardar(p);
    }

    /**
     * Simula los resultados de todos los partidos creados.
     */
    public void simularPartidos(Temporada temporada) {
        logger.info("Simulando partidos...");
        List<Partido> partidos = partidoDAO.listarPorTemporada(temporada.getId());

        for (Partido p : partidos) {
            int golesLocal = random.nextInt(5);
            int golesVisitante = random.nextInt(5);


            p.setGolesLocal(golesLocal);
            p.setGolesVisitante(golesVisitante);
            p.setJugado(true);

            partidoDAO.actualizar(p);

            clasificacionService.actualizarClasificacion(p);

            logger.debug("Jornada " + p.getJornada() + ": " + p.getEquipoLocal().getNombre() +
                    " " + golesLocal + " - " + golesVisitante + " " + p.getEquipoVisitante().getNombre());
        }
        logger.info("Temporada finalizada.");
    }
}
