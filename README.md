# Liga de Fútbol ORM - Simulador Champions League

## Descripción
Proyecto desarrollado en Java con JPA/Hibernate y MySQL que simula una edición de la Champions League (2026).
Versión entregada: V1.0 FINAL.

## Estructura del Proyecto
- **app**: Contiene el `SimulacionMain` y `ConsultasCompeticion` (Reportes).
- **config**: Configuración de `JpaUtil`.
- **dao**: Objetos de Acceso a Datos (CRUD).
- **model**: Entidades JPA (Equipo, Deportista, Partido, etc.).
- **service**: Lógica de negocio (Simulación de partidos, Fichajes, Clasificación).
- **util**: Carga de datos iniciales desde CSV (`CargaDatosIniciales`).

## Ejecución
Al ejecutar `SimulacionMain`, el sistema:
1. Borra y crea la base de datos ` `.
2. Carga equipos, jugadores y patrocinadores desde archivos CSV.
3. Genera el calendario "Round Robin" ida y vuelta.
4. Simula los resultados de los partidos.
5. Ejecuta 5 fichajes aleatorios para la temporada 2027.
6. Imprime por consola 14 consultas analíticas (Clasificación final, Top 3, Fichajes, etc.).

## Tecnologías
- Java 17/21
- Hibernate 6 (JPA)
- MySQL Connector
- Log4j2
- HikariCP

## Autor
Jorge Gómez — Trabajo Fin de Grado del Ciclo Formativo de Grado Superior en Desarrollo de Aplicaciones Multiplataforma (DAM). Curso 2025/2026.
