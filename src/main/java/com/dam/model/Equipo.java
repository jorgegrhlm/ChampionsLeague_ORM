package com.dam.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "teams")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", unique = true)
    private String nombre;

    @Column(name = "initial_budget")
    private Double presupuesto;

    // Relación: El equipo pertenece a UNA competición
    @ManyToOne
    @JoinColumn(name = "competition_id")
    private Competicion competicion;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "stadium_id", referencedColumnName = "id")
    private Estadio estadio;

    @OneToMany(mappedBy = "equipo", fetch = FetchType.LAZY)
    private List<Deportista> deportistas = new ArrayList<>();

    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL)
    private List<Patrocinio> patrocinios = new ArrayList<>();

    public Equipo() {
    }

    public Equipo(String nombre, Double presupuesto) {
        this.nombre = nombre;
        this.presupuesto = presupuesto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPresupuesto() { return presupuesto; }
    public void setPresupuesto(Double presupuesto) { this.presupuesto = presupuesto; }

    public Competicion getCompeticion() { return competicion; }
    public void setCompeticion(Competicion competicion) { this.competicion = competicion; }

    public Estadio getEstadio() { return estadio; }
    public void setEstadio(Estadio estadio) { this.estadio = estadio; }
    public List<Deportista> getDeportistas() { return deportistas; }
    public void setDeportistas(List<Deportista> deportistas) { this.deportistas = deportistas; }
    public List<Patrocinio> getPatrocinios() { return patrocinios; }
    public void setPatrocinios(List<Patrocinio> patrocinios) { this.patrocinios = patrocinios; }

    @Override
    public String toString() {
        return "Equipo{id=" + id + ", nombre='" + nombre + "'}";
    }
}