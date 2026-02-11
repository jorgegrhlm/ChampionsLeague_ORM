package com.dam.app;

import com.dam.config.JpaUtil;
import com.dam.dao.TemporadaDAO;
import com.dam.model.Temporada;
import com.dam.service.FichajesService;
import com.dam.service.SimulacionService;
import com.dam.util.CargaDatosIniciales;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*** Esta clase realiza el arranque de la simulación completa.
 * @author Jorge Gomez
 */
public class SimulacionMain {

    private static final Logger logger = LogManager.getLogger(SimulacionMain.class);

    public static void main(String[] args) {
        try {
            logger.info(">>> INICIO DE LA TEMPORADA <<<");

            // 1. Cargar Datos
            CargaDatosIniciales cargador = new CargaDatosIniciales();
            cargador.cargarDatos();

            // 2. Preparar Servicios
            SimulacionService simulacionService = new SimulacionService();
            FichajesService fichajesService = new FichajesService();
            TemporadaDAO temporadaDAO = new TemporadaDAO();

            // Recuperamos la temporada 2026 creada en la carga
            Temporada temporada2026 = temporadaDAO.buscarPorAnio(2026);

            // 3. Generar Calendario
            simulacionService.generarCalendario(temporada2026);

            // 4. Jugar la Liga
            simulacionService.simularPartidos(temporada2026);

            // 5. Mercado de Fichajes (Simulación inicio 2027)
            fichajesService.ejecutarMercadoDeFichajes(5);

            logger.info(">>> FIN DE LA TEMPORADA <<<");

        } catch (Exception e) {
            logger.error("Error fatal en la aplicación", e);
        } finally {
            JpaUtil.close();
        }
    }
}
