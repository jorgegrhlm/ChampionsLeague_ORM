package com.dam.app;

import com.dam.config.JpaUtil;
import com.dam.dao.*;
import com.dam.model.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;

import java.time.LocalDate;
import java.util.List;

/*** Esta clase se encarga de ejecutar las 14 consultas solicitadas en el enunciado.
 * @author Tu Nombre Apellidos
 */
public class ConsultasCompeticion {

    private final EquipoDAO equipoDAO = new EquipoDAO();
    private final DeportistaDAO deportistaDAO = new DeportistaDAO();
    private final TransferenciaDAO transferenciaDAO = new TransferenciaDAO();
    private final ClasificacionDAO clasificacionDAO = new ClasificacionDAO();
    private final CompeticionDAO competicionDAO = new CompeticionDAO();

    public void ejecutarConsultas() {
        System.out.println("\n=======================================================");
        System.out.println("   EJECUTANDO CONSULTAS   ");
        System.out.println("=======================================================\n");

        EntityManager em = JpaUtil.getEntityManager();

        try {
            // 1. Consulta Nativa: Características de la competición
            System.out.println("## 1. Consulta nativa características competición ##");
            Query nativeQuery = em.createNativeQuery("SELECT * FROM competitions", Competicion.class);
            List<Competicion> competiciones = nativeQuery.getResultList();
            competiciones.forEach(c -> System.out.println("Competición: " + c.getNombre() + " | Fundada: " + c.getFechaCreacion()));
            System.out.println("##################### FIN Consulta 1 #################################\n");


            // 2. Recupera todos los equipos (Uso de DAO)
            System.out.println("## 2. Consulta y recupera todos los equipos participantes ##");
            List<Equipo> equipos = equipoDAO.listarTodos();
            equipos.forEach(e -> System.out.println("- " + e.getNombre() + " (" + e.getCiudad() + ")"));
            System.out.println("##################### FIN Consulta 2 #################################\n");


            // 3. Deportistas de un equipo específico (Ej: Real Madrid)
            System.out.println("## 3. Obtén la lista de todos los deportistas de un equipo específico (Real Madrid) ##");
            // Buscamos el ID del Madrid primero (suponiendo que existe tras la carga)
            Equipo madrid = equipos.stream().filter(e -> e.getNombre().contains("Real Madrid")).findFirst().orElse(equipos.get(0));

            List<Deportista> jugadoresMadrid = em.createQuery("SELECT d FROM Deportista d WHERE d.equipo.id = :id", Deportista.class)
                    .setParameter("id", madrid.getId())
                    .getResultList();

            jugadoresMadrid.forEach(d -> System.out.println(d.getPosicion() + ": " + d.getNombre()));
            System.out.println("##################### FIN Consulta 3 #################################\n");


            // 4. Patrocinadores de un equipo
            System.out.println("## 4. Identifica y lista todos los patrocinadores de un equipo (FC Barcelona) ##");
            Equipo barca = equipos.stream().filter(e -> e.getNombre().contains("Barcelona")).findFirst().orElse(equipos.get(1));

            List<String> sponsors = em.createQuery(
                            "SELECT p.patrocinador.nombre FROM Patrocinio p WHERE p.equipo.id = :id", String.class)
                    .setParameter("id", barca.getId())
                    .getResultList();

            sponsors.forEach(s -> System.out.println("Sponsor: " + s));
            System.out.println("##################### FIN Consulta 4 #################################\n");


            // 5. Deportistas y Patrocinadores de un equipo
            System.out.println("## 5. Genera lista de deportistas y patrocinadores de un equipo (Man. City) ##");
            Equipo city = equipos.stream().filter(e -> e.getNombre().contains("City")).findFirst().orElse(equipos.get(2));

            System.out.println("--> Plantilla:");
            deportistaDAO.listarPorEquipo(city.getId()).forEach(d -> System.out.println("   " + d.getNombre()));

            System.out.println("--> Sponsors:");
            em.createQuery("SELECT p.patrocinador.nombre FROM Patrocinio p WHERE p.equipo.id = :id", String.class)
                    .setParameter("id", city.getId())
                    .getResultList()
                    .forEach(s -> System.out.println("   " + s));

            System.out.println("##################### FIN Consulta 5 #################################\n");


            // 6. Edad promedio (JPQL con función de agregación)
            System.out.println("## 6. Calcula la edad promedio de los deportistas de un equipo (AC Milan) ##");
            Equipo milan = equipos.stream().filter(e -> e.getNombre().contains("Milan")).findFirst().orElse(equipos.get(3));

            // Calculamos promedio aproximado usando el año de nacimiento vs año actual
            Double edadPromedio = em.createQuery(
                            "SELECT AVG(2026 - YEAR(d.fechaNacimiento)) FROM Deportista d WHERE d.equipo.id = :id", Double.class)
                    .setParameter("id", milan.getId())
                    .getSingleResult();

            System.out.printf("Edad promedio AC Milan: %.2f años\n", edadPromedio);
            System.out.println("##################### FIN Consulta 6 #################################\n");


            // 7. Agrupación (Deportistas > 23 años por nacionalidad)
            System.out.println("## 7. Cuenta deportistas > 23 años agrupados por nacionalidad ##");
            // Nota: Usamos 2026 como año base. > 23 años significa nacidos antes de 2003
            List<Object[]> agrupacion = em.createQuery(
                            "SELECT d.nacionalidad, COUNT(d) FROM Deportista d WHERE YEAR(d.fechaNacimiento) < 2003 GROUP BY d.nacionalidad", Object[].class)
                    .getResultList();

            agrupacion.forEach(fila -> System.out.println("País: " + fila[0] + " | Cantidad: " + fila[1]));
            System.out.println("##################### FIN Consulta 7 #################################\n");


            // 8. Visualiza clasificación (Inicio, Mitad, Fin)
            System.out.println("## 8. Visualiza la clasificación ##");
            System.out.println("--- Inicio Temporada (Todos 0) ---");
            System.out.println("Todos los equipos comienzan con 0 puntos.");

            System.out.println("--- Final Temporada 2026 (Actual) ---");
            // Asumimos que la temporada ID 1 es la 2026
            List<ClasificacionEntrada> tabla = clasificacionDAO.obtenerClasificacionOrdenada(1L);
            int pos = 1;
            for (ClasificacionEntrada fila : tabla) {
                System.out.printf("%d. %-20s PTS: %d (PG: %d | PE: %d | PP: %d)\n",
                        pos++, fila.getEquipo().getNombre(), fila.getPuntos(),
                        fila.getVictorias(), fila.getEmpates(), fila.getDerrotas());
            }
            System.out.println("##################### FIN Consulta 8 #################################\n");


            // 9. Top 3 y Bottom 3
            System.out.println("## 9. Muestra los 3 mejores y los 3 peores equipos ##");
            if (tabla.size() >= 3) {
                System.out.println("TOP 3:");
                for (int i = 0; i < 3; i++) System.out.println("   " + (i+1) + ". " + tabla.get(i).getEquipo().getNombre() + " (" + tabla.get(i).getPuntos() + "pts)");

                System.out.println("BOTTOM 3:");
                int total = tabla.size();
                for (int i = total - 3; i < total; i++) System.out.println("   " + (i+1) + ". " + tabla.get(i).getEquipo().getNombre() + " (" + tabla.get(i).getPuntos() + "pts)");
            }
            System.out.println("##################### FIN Consulta 9 #################################\n");


            // 10. NamedQuery: Nuevas incorporaciones
            System.out.println("## 10. Nuevas incorporaciones (NamedQuery) ##");
            // Buscamos fichajes hechos en 2027 (simulados en el paso anterior)
            List<Deportista> fichajes = em.createNamedQuery("Deportista.buscarNuevasIncorporaciones", Deportista.class)
                    .setParameter("fechaCorte", LocalDate.of(2027, 1, 1))
                    .getResultList();

            if (fichajes.isEmpty()) System.out.println("No se detectaron nuevas incorporaciones tras la fecha de corte.");
            fichajes.forEach(d -> System.out.println("Nuevo Fichaje: " + d.getNombre() + " -> " + d.getEquipo().getNombre()));
            System.out.println("##################### FIN Consulta 10 ################################\n");


            // 11. Todos los fichajes (histórico tabla transfers)
            System.out.println("## 11. Enumera todos los fichajes realizados (Historial) ##");
            List<Transferencia> transferencias = transferenciaDAO.listarTodas();
            transferencias.forEach(t -> System.out.printf("Transferencia: %s | De: %s -> A: %s | Monto: %.2f M\n",
                    t.getDeportista().getNombre(), t.getEquipoOrigen().getNombre(), t.getEquipoDestino().getNombre(), t.getMonto()));
            System.out.println("##################### FIN Consulta 11 ################################\n");


            // 12. Recuento total deportistas
            System.out.println("## 12. Recuento del total de deportistas en la competición ##");
            Long totalJugadores = em.createQuery("SELECT COUNT(d) FROM Deportista d", Long.class).getSingleResult();
            System.out.println("Total jugadores registrados: " + totalJugadores);
            System.out.println("##################### FIN Consulta 12 ################################\n");


            // 13. Patrocinadores comunes entre dos equipos
            System.out.println("## 13. Dado dos equipos (Madrid y Bayern) muestra sus patrocinadores comunes ##");
            Equipo eq1 = equipos.stream().filter(e -> e.getNombre().contains("Madrid")).findFirst().get();
            Equipo eq2 = equipos.stream().filter(e -> e.getNombre().contains("Bayern")).findFirst().get();

            System.out.println("Comparando: " + eq1.getNombre() + " vs " + eq2.getNombre());

            List<String> comunes = em.createQuery(
                            "SELECT p1.patrocinador.nombre FROM Patrocinio p1, Patrocinio p2 " +
                                    "WHERE p1.patrocinador.id = p2.patrocinador.id " +
                                    "AND p1.equipo.id = :id1 AND p2.equipo.id = :id2", String.class)
                    .setParameter("id1", eq1.getId())
                    .setParameter("id2", eq2.getId())
                    .getResultList();

            if (comunes.isEmpty()) System.out.println("No tienen patrocinadores en común.");
            comunes.forEach(s -> System.out.println("Patrocinador común: " + s));
            System.out.println("##################### FIN Consulta 13 ################################\n");


            // 14. CriteriaQuery (3 ejemplos)
            System.out.println("## 14. CriteriaQuery: Filtros dinámicos ##");
            CriteriaBuilder cb = em.getCriteriaBuilder();

            // A) Todos los atributos: Jugadores Españoles del Barcelona ordenados por nombre
            System.out.println("--- A) Jugadores Españoles del Barcelona ---");
            CriteriaQuery<Deportista> cq1 = cb.createQuery(Deportista.class);
            Root<Deportista> root1 = cq1.from(Deportista.class);

            Predicate paisEs = cb.equal(root1.get("nacionalidad"), "Espana");
            Predicate esBarca = cb.equal(root1.get("equipo").get("id"), barca.getId());

            cq1.select(root1).where(cb.and(paisEs, esBarca)).orderBy(cb.asc(root1.get("nombre")));

            em.createQuery(cq1).getResultList().forEach(d -> System.out.println("   " + d.getNombre()));


            // B) Parte de atributos: Solo Nombres de porteros
            System.out.println("--- B) Nombres de todos los Porteros ---");
            CriteriaQuery<String> cq2 = cb.createQuery(String.class);
            Root<Deportista> root2 = cq2.from(Deportista.class);

            cq2.select(root2.get("nombre")).where(cb.equal(root2.get("posicion"), "Portero"));

            em.createQuery(cq2).setMaxResults(5).getResultList().forEach(n -> System.out.println("   Portero: " + n));


            // C) Filtro numérico: Jugadores nacidos después del 2000 (Jovenes)
            System.out.println("--- C) Jugadores nacidos después del 2000 (Top 5) ---");
            CriteriaQuery<Deportista> cq3 = cb.createQuery(Deportista.class);
            Root<Deportista> root3 = cq3.from(Deportista.class);

            Predicate joven = cb.greaterThan(root3.get("fechaNacimiento"), LocalDate.of(2000, 12, 31));
            cq3.select(root3).where(joven);

            em.createQuery(cq3).setMaxResults(5).getResultList().forEach(d -> System.out.println("   Joven: " + d.getNombre() + " (" + d.getFechaNacimiento() + ")"));

            System.out.println("##################### FIN Consulta 14 ################################\n");

        } finally {
            em.close();
        }
    }
}
