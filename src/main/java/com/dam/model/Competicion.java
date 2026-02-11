package com.dam.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/*** Esta clase se encarga de definir los datos generales de la competición.
 * @author Jorge Gomez
 */


@Entity
@Table(name = "competitions")
public class Competicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String nombre;

    @Column(name = "creation_date")
    private LocalDate fechaCreacion;

    // Relación directa: Una competición tiene muchos equipos
    @OneToMany(mappedBy = "competicion", cascade = CascadeType.ALL)
    private List<Equipo> equipos = new ArrayList<>();

    // Una competición tiene muchas temporadas (historial: 2026, 2027...)
    @OneToMany(mappedBy = "competicion", cascade = CascadeType.ALL)
    private List<Temporada> temporadas = new ArrayList<>();

    public Competicion() {
    }

    public Competicion(String nombre, LocalDate fechaCreacion) {
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public List<Equipo> getEquipos() { return equipos; }
    public void setEquipos(List<Equipo> equipos) { this.equipos = equipos; }

    public List<Temporada> getTemporadas() { return temporadas; }
    public void setTemporadas(List<Temporada> temporadas) { this.temporadas = temporadas; }

    @Override
    public String toString() {
        return "Competicion{id=" + id + ", nombre='" + nombre + "'}";
    }
}