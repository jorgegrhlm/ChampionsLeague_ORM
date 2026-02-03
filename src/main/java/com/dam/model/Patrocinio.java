package com.dam.model;

import jakarta.persistence.*;

/*** Esta clase vincula Equipo y Patrocinador.
 * @author Tu Nombre Apellidos
 */
@Entity
@Table(name = "sponsorships")
public class Patrocinio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Equipo equipo;

    @ManyToOne
    @JoinColumn(name = "sponsor_id")
    private Patrocinador patrocinador;

    @Column(name = "contract_amount")
    private Double montoContrato;

    public Patrocinio() {
    }

    public Patrocinio(Equipo equipo, Patrocinador patrocinador, Double montoContrato) {
        this.equipo = equipo;
        this.patrocinador = patrocinador;
        this.montoContrato = montoContrato;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Equipo getEquipo() { return equipo; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    public Patrocinador getPatrocinador() { return patrocinador; }
    public void setPatrocinador(Patrocinador patrocinador) { this.patrocinador = patrocinador; }

    public Double getMontoContrato() { return montoContrato; }
    public void setMontoContrato(Double montoContrato) { this.montoContrato = montoContrato; }

    @Override
    public String toString() {
        return "Patrocinio{id=" + id + ", monto=" + montoContrato + "}";
    }
}