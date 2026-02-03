package com.dam.model;

import jakarta.persistence.*;

/*** Esta clase guarda las estadísticas.
 * @author Tu Nombre Apellidos
 */
@Entity
@Table(name = "standings_entries")
public class ClasificacionEntrada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Equipo equipo;

    @ManyToOne
    @JoinColumn(name = "season_id")
    private Temporada temporada;

    @Column(name = "points")
    private int puntos;
    @Column(name = "wins")
    private int victorias;
    @Column(name = "draws")
    private int empates;
    @Column(name = "losses")
    private int derrotas;
    @Column(name = "goals_for")
    private int golesFavor;
    @Column(name = "goals_against")
    private int golesContra;

    public ClasificacionEntrada() {
    }

    public ClasificacionEntrada(Equipo equipo, Temporada temporada) {
        this.equipo = equipo;
        this.temporada = temporada;
    }

    // Getters y Setters completos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Equipo getEquipo() { return equipo; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }
    public Temporada getTemporada() { return temporada; }
    public void setTemporada(Temporada temporada) { this.temporada = temporada; }
    public int getPuntos() { return puntos; }
    public void setPuntos(int puntos) { this.puntos = puntos; }
    public int getVictorias() { return victorias; }
    public void setVictorias(int victorias) { this.victorias = victorias; }
    public int getEmpates() { return empates; }
    public void setEmpates(int empates) { this.empates = empates; }
    public int getDerrotas() { return derrotas; }
    public void setDerrotas(int derrotas) { this.derrotas = derrotas; }
    public int getGolesFavor() { return golesFavor; }
    public void setGolesFavor(int golesFavor) { this.golesFavor = golesFavor; }
    public int getGolesContra() { return golesContra; }
    public void setGolesContra(int golesContra) { this.golesContra = golesContra; }

    @Override
    public String toString() {
        return "Posicion{Equipo=" + (equipo != null ? equipo.getNombre() : "?") + ", Puntos=" + puntos + "}";
    }
}