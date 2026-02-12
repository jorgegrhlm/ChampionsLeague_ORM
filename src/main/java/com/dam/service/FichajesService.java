package com.dam.service;

import com.dam.dao.DeportistaDAO;
import com.dam.dao.EquipoDAO;
import com.dam.dao.TransferenciaDAO;
import com.dam.model.Deportista;
import com.dam.model.Equipo;
import com.dam.model.Transferencia;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

/*** Esta clase gestiona el mercado de fichajes entre equipos.
 * @author Jorge Gomez
 */
public class FichajesService {

    private final DeportistaDAO deportistaDAO = new DeportistaDAO();
    private final EquipoDAO equipoDAO = new EquipoDAO();
    private final TransferenciaDAO transferenciaDAO = new TransferenciaDAO();
    private final Random random = new Random();

    public void ejecutarMercadoDeFichajes(int numeroFichajes) {
        System.out.println("-------INICIANDO MERCADO DE FICHAJES 2027 -------...");

        List<Equipo> equipos = equipoDAO.listarTodos();
        List<Deportista> todosJugadores = deportistaDAO.listarTodos();

        for (int i = 0; i < numeroFichajes; i++) {
            // 1. Elegir jugador al azar
            Deportista jugador = todosJugadores.get(random.nextInt(todosJugadores.size()));
            Equipo equipoOrigen = jugador.getEquipo();

            // 2. Elegir destino distinto al origen
            Equipo equipoDestino;
            do {
                equipoDestino = equipos.get(random.nextInt(equipos.size()));
            } while (equipoDestino.getId().equals(equipoOrigen.getId()));

            // 3. Realizar el traspaso
            realizarTraspaso(jugador, equipoOrigen, equipoDestino);
        }
    }

    private void realizarTraspaso(Deportista jugador, Equipo origen, Equipo destino) {
        // monto aleatorio (entre 10M y 100M)
        double monto = 10000000.00 + (90000000.00 * random.nextDouble());

        // Registrar Histórico
        Transferencia transferencia = new Transferencia();
        transferencia.setDeportista(jugador);
        transferencia.setEquipoOrigen(origen);
        transferencia.setEquipoDestino(destino);
        transferencia.setFecha(LocalDate.of(2027, 1, 15)); // Fecha simulada 2027
        transferencia.setMonto(monto);

        transferenciaDAO.guardar(transferencia);

        // Actualizar Jugador
        jugador.setEquipo(destino);
        // Actualizamos fecha de fichaje para la Query de "Nuevas incorporaciones"
        jugador.setFechaFichaje(LocalDate.of(2027, 1, 15));

        deportistaDAO.actualizar(jugador);

        System.out.println(String.format("FICHAJE: %s pasa de %s a %s por %.2f M€",
                jugador.getNombre(), origen.getNombre(), destino.getNombre(), monto / 1_000_000));
    }
}
