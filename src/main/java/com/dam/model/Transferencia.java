package com.dam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/*** Esta clase registra fichajes históricos.
 * @author Tu Nombre Apellidos
 */
@Entity
@Table(name = "transfers")
public class Transferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "athlete_id")
    private Deportista deportista;

    @ManyToOne
    @JoinColumn(name = "origin_team_id")
    private Equipo equipoOrigen;

    @ManyToOne
    @JoinColumn(name = "destination_team_id")
    private Equipo equipoDestino;

    @Column(name = "transfer_date")
    private LocalDate fecha;

    @Column(name = "amount")
    private Double monto;

    public Transferencia() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Deportista getDeportista() { return deportista; }
    public void setDeportista(Deportista deportista) { this.deportista = deportista; }
    public Equipo getEquipoOrigen() { return equipoOrigen; }
    public void setEquipoOrigen(Equipo equipoOrigen) { this.equipoOrigen = equipoOrigen; }
    public Equipo getEquipoDestino() { return equipoDestino; }
    public void setEquipoDestino(Equipo equipoDestino) { this.equipoDestino = equipoDestino; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }

    @Override
    public String toString() {
        return "Transferencia{Jugador=" + (deportista != null ? deportista.getNombre() : "?") + ", Monto=" + monto + "}";
    }
}