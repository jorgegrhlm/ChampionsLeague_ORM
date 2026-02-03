package com.dam.model;

import jakarta.persistence.*;

/*** Esta clase se encarga de representar el estadio.
 * @author Tu Nombre Apellidos
 */
@Entity
@Table(name = "stadiums")
public class Estadio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String nombre;

    @Column(name = "capacity")
    private int capacidad;

    @Column(name = "city")
    private String ciudad;

    @OneToOne(mappedBy = "estadio")
    private Equipo equipo;

    public Estadio() {
    }

    public Estadio(String nombre, String ciudad, int capacidad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.capacidad = capacidad;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public Equipo getEquipo() { return equipo; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    @Override
    public String toString() {
        return "Estadio{id=" + id + ", nombre='" + nombre + "', ciudad='" + ciudad + "'}";
    }
}