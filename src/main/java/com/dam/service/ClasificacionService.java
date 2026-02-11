package com.dam.service;

import com.dam.dao.ClasificacionDAO;
import com.dam.model.ClasificacionEntrada;
import com.dam.model.Equipo;
import com.dam.model.Partido;
import com.dam.model.Temporada;

import java.util.List;

/*** Esta clase gestiona la lógica de puntos y posicionamiento en la tabla.
 * @author Jorge Gomez
 */
public class ClasificacionService {

    private final ClasificacionDAO clasificacionDAO = new ClasificacionDAO();

    /**
     * Actualiza la tabla de posiciones basándose en el resultado de un partido.
     */
    public void actualizarClasificacion(Partido partido) {
        //equipo Local
        actualizarEquipo(partido.getEquipoLocal(), partido.getTemporada(),
                partido.getGolesLocal(), partido.getGolesVisitante());
        // equipo Visitante
        actualizarEquipo(partido.getEquipoVisitante(), partido.getTemporada(),
                partido.getGolesVisitante(), partido.getGolesLocal());
    }

    private void actualizarEquipo(Equipo equipo, Temporada temporada, int golesFavor, int golesContra) {

        List<ClasificacionEntrada> tabla = clasificacionDAO.obtenerClasificacionOrdenada(temporada.getId());
        ClasificacionEntrada entrada = tabla.stream()
                .filter(e -> e.getEquipo().getId().equals(equipo.getId()))
                .findFirst()
                .orElse(new ClasificacionEntrada(equipo, temporada));

        // Actualizar Estadísticas
        entrada.setGolesFavor(entrada.getGolesFavor() + golesFavor);
        entrada.setGolesContra(entrada.getGolesContra() + golesContra);

        if (golesFavor > golesContra) {
            entrada.setPuntos(entrada.getPuntos() + 3);
            entrada.setVictorias(entrada.getVictorias() + 1);
        } else if (golesFavor == golesContra) {
            entrada.setPuntos(entrada.getPuntos() + 1);
            entrada.setEmpates(entrada.getEmpates() + 1);
        } else {
            entrada.setDerrotas(entrada.getDerrotas() + 1);
        }

        // Guardar cambios
        clasificacionDAO.guardarOActualizar(entrada);
    }
}

