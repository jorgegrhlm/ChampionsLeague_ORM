package com.dam.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/*** Esta clase se encarga de gestionar la edición anual de la liga.
 * @author Tu Jorge Gomez
 */


@Entity
@Table(name = "seasons")
public class Temporada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "year")
    private int anio;

    // Saber a qué liga pertenece esta temporada 2026
    @ManyToOne
    @JoinColumn(name = "competition_id")
    private Competicion competicion;

    @OneToMany(mappedBy = "temporada", cascade = CascadeType.ALL)
    private List<Partido> partidos = new ArrayList<>();

    @OneToMany(mappedBy = "temporada", cascade = CascadeType.ALL)
    private List<ClasificacionEntrada> clasificaciones = new ArrayList<>();

    public Temporada() {
    }

    public Temporada(int anio) {
        this.anio = anio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public Competicion getCompeticion() { return competicion; }
    public void setCompeticion(Competicion competicion) { this.competicion = competicion; }

    public List<Partido> getPartidos() { return partidos; }
    public void setPartidos(List<Partido> partidos) { this.partidos = partidos; }
    public List<ClasificacionEntrada> getClasificaciones() { return clasificaciones; }
    public void setClasificaciones(List<ClasificacionEntrada> clasificaciones) { this.clasificaciones = clasificaciones; }

    @Override
    public String toString() {
        return "Temporada{anio=" + anio + "}";
    }
}