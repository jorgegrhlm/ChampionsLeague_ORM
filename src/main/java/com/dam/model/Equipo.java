package com.dam.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/*** Esta clase se encarga de representar a los equipos.
 * @author Jorge Gomez
 */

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

    @Column(name = "city")
    private String ciudad;

    @ManyToOne
    @JoinColumn(name = "competition_id")
    private Competicion competicion;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "stadium_id", referencedColumnName = "id")
    private Estadio estadio;


    // 1. Jugadores: Si se va el equipo, se van los jugadores
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Deportista> deportistas = new ArrayList<>();

    // 2. Patrocinios: Se borran los contratos
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL)
    private List<Patrocinio> patrocinios = new ArrayList<>();

    // 3. Clasificación: Se borran sus puntos en la tabla
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL)
    private List<ClasificacionEntrada> clasificaciones = new ArrayList<>();

    // 4. Partidos como Local: Se borran los partidos jugados en casa
    @OneToMany(mappedBy = "equipoLocal", cascade = CascadeType.ALL)
    private List<Partido> partidosLocal = new ArrayList<>();

    // 5. Partidos como Visitante: Se borran los partidos jugados fuera
    @OneToMany(mappedBy = "equipoVisitante", cascade = CascadeType.ALL)
    private List<Partido> partidosVisitante = new ArrayList<>();

    // 6. Transferencias (Salidas): Se borra el historial de ventas
    @OneToMany(mappedBy = "equipoOrigen", cascade = CascadeType.ALL)
    private List<Transferencia> transferenciasSalida = new ArrayList<>();

    // 7. Transferencias (Entradas): Se borra el historial de compras
    @OneToMany(mappedBy = "equipoDestino", cascade = CascadeType.ALL)
    private List<Transferencia> transferenciasEntrada = new ArrayList<>();


    public Equipo() {
    }

    public Equipo(String nombre, String ciudad, Double presupuesto) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.presupuesto = presupuesto;
    }

    // Getters y Setters básicos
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
    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    // Getters y Setters de las listas (Necesarios para JPA)
    public List<Deportista> getDeportistas() { return deportistas; }
    public void setDeportistas(List<Deportista> deportistas) { this.deportistas = deportistas; }

    public List<Patrocinio> getPatrocinios() { return patrocinios; }
    public void setPatrocinios(List<Patrocinio> patrocinios) { this.patrocinios = patrocinios; }

    public List<ClasificacionEntrada> getClasificaciones() { return clasificaciones; }
    public void setClasificaciones(List<ClasificacionEntrada> clasificaciones) { this.clasificaciones = clasificaciones; }

    public List<Partido> getPartidosLocal() { return partidosLocal; }
    public void setPartidosLocal(List<Partido> partidosLocal) { this.partidosLocal = partidosLocal; }

    public List<Partido> getPartidosVisitante() { return partidosVisitante; }
    public void setPartidosVisitante(List<Partido> partidosVisitante) { this.partidosVisitante = partidosVisitante; }

    public List<Transferencia> getTransferenciasSalida() { return transferenciasSalida; }
    public void setTransferenciasSalida(List<Transferencia> transferenciasSalida) { this.transferenciasSalida = transferenciasSalida; }

    public List<Transferencia> getTransferenciasEntrada() { return transferenciasEntrada; }
    public void setTransferenciasEntrada(List<Transferencia> transferenciasEntrada) { this.transferenciasEntrada = transferenciasEntrada; }

    @Override
    public String toString() {
        return "Equipo{id=" + id + ", nombre='" + nombre + "'}";
    }
}