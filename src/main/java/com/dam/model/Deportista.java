package com.dam.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

/*** Esta clase se encarga de gestionar la información de los jugadores.
 * @author Jorge Gomez
 */
@Entity
@Table(name = "athletes")
@NamedQuery(
        name = "Deportista.buscarNuevasIncorporaciones",
        query = "SELECT d FROM Deportista d WHERE d.fechaFichaje >= :fechaCorte"
)
public class Deportista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String nombre;

    @Column(name = "nationality")
    private String nacionalidad;

    @Column(name = "birth_date")
    private LocalDate fechaNacimiento;

    @Column(name = "position")
    private String posicion;

    @Column(name = "signing_date")
    private LocalDate fechaFichaje;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Equipo equipo;

    @OneToMany(mappedBy = "deportista", cascade = CascadeType.ALL)
    private List<Transferencia> transferencias = new ArrayList<>();

    public Deportista() {
    }

    public Deportista(String nombre, String nacionalidad, LocalDate fechaNacimiento, String posicion) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.fechaNacimiento = fechaNacimiento;
        this.posicion = posicion;
        this.fechaFichaje = LocalDate.now();
    }

    // Método de lógica (no es Getter/Setter puro)
    public int getEdad() {
        if (fechaNacimiento != null) {
            return Period.between(fechaNacimiento, LocalDate.now()).getYears();
        }
        return 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public LocalDate getFechaFichaje() { return fechaFichaje; }
    public void setFechaFichaje(LocalDate fechaFichaje) { this.fechaFichaje = fechaFichaje; }

    public Equipo getEquipo() { return equipo; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    @Override
    public String toString() {
        return "Deportista{id=" + id + ", nombre='" + nombre + "', edad=" + getEdad() + "}";
    }
}