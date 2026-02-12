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
            // Instanciamos la carga de datos y llamamos al metodo Cargar Datos
            CargaDatosIniciales cargadorDeDatos = new CargaDatosIniciales();
            cargadorDeDatos.cargarDatos();
            // Instanciamos los services
            SimulacionService simulacionService = new SimulacionService();
            FichajesService fichajesService = new FichajesService();
            TemporadaDAO temporadaDAO = new TemporadaDAO();
            System.out.println("---- INICIO DE LA TEMPORADA CHAMPIONS LEAGUE ----");
            //Creamos la temporada actual
            Temporada temporada2026 = temporadaDAO.buscarPorAnio(2026);
            // Simulamos la Liga
            simulacionService.generarCalendario(temporada2026);
            simulacionService.simularPartidos(temporada2026);
            fichajesService.ejecutarMercadoDeFichajes(5);

            System.out.println("---- FIN DE LA TEMPORADA. HACIENDO CONSULTAS... ----");

            // Ejecutamos las consultas.
            ConsultasCompeticion consultas = new ConsultasCompeticion();
            consultas.ejecutarConsultas();

        } catch (Exception e) {
            logger.error("Error fatal en la aplicación", e);
            e.printStackTrace();
        } finally {
            JpaUtil.close();
        }
    }
}
