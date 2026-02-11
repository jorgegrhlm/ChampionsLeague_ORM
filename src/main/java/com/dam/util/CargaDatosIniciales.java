package com.dam.util;

import com.dam.dao.*;
import com.dam.model.*;
import java.io.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/*** Esta clase carga los datos reales desde 3 archivos CSV.
 * @author Jorge Gomez
 */
public class CargaDatosIniciales {

    private static final String FILE_EQUIPOS = "equipos.csv";
    private static final String FILE_JUGADORES = "jugadores.csv";
    private static final String FILE_PATROCINADORES = "patrocinadores.csv";

    // DAOs
    private final CompeticionDAO competicionDAO = new CompeticionDAO();
    private final TemporadaDAO temporadaDAO = new TemporadaDAO();
    private final EquipoDAO equipoDAO = new EquipoDAO();
    private final DeportistaDAO deportistaDAO = new DeportistaDAO();
    private final PatrocinadorDAO patrocinadorDAO = new PatrocinadorDAO();
    private final PatrocinioDAO patrocinioDAO = new PatrocinioDAO();

    // Mapa temporal para vincular jugadores con equipos sin ir a la BD constantemente
    private Map<String, Equipo> mapaEquipos = new HashMap<>();
    private Map<String, Patrocinador> mapaPatrocinadores = new HashMap<>();

    public void cargarDatos() {
        System.out.println("---> INICIANDO CARGA MASIVA DE DATOS ...");

        // 1. Crear Liga y Temporada
        Competicion champions = new Competicion("Champions League", LocalDate.of(1955, 9, 4));
        competicionDAO.guardar(champions);

        Temporada temporada2026 = new Temporada(2026);
        temporada2026.setCompeticion(champions);
        temporadaDAO.guardar(temporada2026);

        // 2. Cargar Equipos
        cargarEquipos(champions);

        // 3. Cargar Jugadores
        cargarJugadores();

        // 4. Cargar Patrocinadores
        cargarPatrocinios();

        System.out.println(">>> CARGA COMPLETA.");
    }

    private void cargarEquipos(Competicion competicion) {
        System.out.println("... Cargando Equipos ...");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_EQUIPOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(";");

                // Datos: Nombre;Ciudad;Estadio;Capacidad;Presupuesto
                String nombre = datos[0].trim();
                String ciudad = datos[1].trim();
                String estadioNombre = datos[2].trim();
                int capacidad = Integer.parseInt(datos[3].trim());
                Double presupuesto = Double.parseDouble(datos[4].trim());

                Equipo equipo = new Equipo(nombre, presupuesto);
                equipo.setCompeticion(competicion);

                Estadio estadio = new Estadio(estadioNombre, ciudad, capacidad);
                equipo.setEstadio(estadio);
                estadio.setEquipo(equipo);

                equipoDAO.guardar(equipo);

                // Guardar en memoria para usarlo después
                mapaEquipos.put(nombre, equipo);
            }
        } catch (IOException e) {
            System.err.println("Error leyendo " + FILE_EQUIPOS + ": " + e.getMessage());
        }
    }

    private void cargarJugadores() {
        System.out.println("---> Cargando Jugadores ...");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_JUGADORES))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(";");

                // Datos: Equipo;Nombre;Nacionalidad;FechaNacimiento;Posicion
                String nombreEquipo = datos[0].trim();
                String nombreJugador = datos[1].trim();
                String nacionalidad = datos[2].trim();
                LocalDate nacimiento = LocalDate.parse(datos[3].trim()); // Formato YYYY-MM-DD
                String posicion = datos[4].trim();

                Equipo equipo = mapaEquipos.get(nombreEquipo);
                if (equipo != null) {
                    Deportista jugador = new Deportista(nombreJugador, nacionalidad, nacimiento, posicion);
                    jugador.setEquipo(equipo);
                    deportistaDAO.guardar(jugador);
                } else {
                    System.err.println("ADVERTENCIA: Equipo no encontrado para jugador: " + nombreJugador);
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo " + FILE_JUGADORES + ": " + e.getMessage());
        }
    }

    private void cargarPatrocinios() {
        System.out.println("---> Cargando Patrocinadores ...");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATROCINADORES))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(";");

                // Datos: Equipo;Patrocinador;Monto
                String nombreEquipo = datos[0].trim();
                String nombreMarca = datos[1].trim();
                Double monto = Double.parseDouble(datos[2].trim());

                Equipo equipo = mapaEquipos.get(nombreEquipo);

                // Verificar si la marca ya existe en memoria para no duplicarla
                Patrocinador patrocinador = mapaPatrocinadores.get(nombreMarca);
                if (patrocinador == null) {
                    patrocinador = new Patrocinador(nombreMarca);
                    patrocinadorDAO.guardar(patrocinador);
                    mapaPatrocinadores.put(nombreMarca, patrocinador);
                }

                if (equipo != null) {
                    Patrocinio patrocinio = new Patrocinio(equipo, patrocinador, monto);
                    patrocinioDAO.guardar(patrocinio);
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo " + FILE_PATROCINADORES + ": " + e.getMessage());
        }
    }
}
