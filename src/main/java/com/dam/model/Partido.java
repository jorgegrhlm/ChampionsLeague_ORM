package com.dam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/*** Esta clase se encarga de representar un enfrentamiento.
 * @author Tu Nombre Apellidos
 */
@Entity
@Table(name = "matches")
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "matchday")
    private int jornada;

    @Column(name = "match_date")
    private LocalDate fechaPartido;

    @ManyToOne
    @JoinColumn(name = "home_team_id")
    private Equipo equipoLocal;

    @ManyToOne
    @JoinColumn(name = "away_team_id")
    private Equipo equipoVisitante;

    @Column(name = "home_score")
    private Integer golesLocal;

    @Column(name = "away_score")
    private Integer golesVisitante;

    @ManyToOne
    @JoinColumn(name = "season_id")
    private Temporada temporada;

    @Column(name = "played")
    private boolean jugado;

    public Partido() {
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getJornada() { return jornada; }
    public void setJornada(int jornada) { this.jornada = jornada; }

    public LocalDate getFechaPartido() { return fechaPartido; }
    public void setFechaPartido(LocalDate fechaPartido) { this.fechaPartido = fechaPartido; }

    public Equipo getEquipoLocal() { return equipoLocal; }
    public void setEquipoLocal(Equipo equipoLocal) { this.equipoLocal = equipoLocal; }

    public Equipo getEquipoVisitante() { return equipoVisitante; }
    public void setEquipoVisitante(Equipo equipoVisitante) { this.equipoVisitante = equipoVisitante; }

    public Integer getGolesLocal() { return golesLocal; }
    public void setGolesLocal(Integer golesLocal) { this.golesLocal = golesLocal; }

    public Integer getGolesVisitante() { return golesVisitante; }
    public void setGolesVisitante(Integer golesVisitante) { this.golesVisitante = golesVisitante; }

    public Temporada getTemporada() { return temporada; }
    public void setTemporada(Temporada temporada) { this.temporada = temporada; }

    public boolean isJugado() { return jugado; }
    public void setJugado(boolean jugado) { this.jugado = jugado; }

    @Override
    public String toString() {
        return "Partido{Jornada=" + jornada + ", " +
                (equipoLocal != null ? equipoLocal.getNombre() : "N/A") + " vs " +
                (equipoVisitante != null ? equipoVisitante.getNombre() : "N/A") + "}";
    }
}