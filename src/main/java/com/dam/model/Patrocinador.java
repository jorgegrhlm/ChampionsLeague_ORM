    package com.dam.model;

    import jakarta.persistence.*;
    import java.util.ArrayList;
    import java.util.List;

    /*** Esta clase se encarga de representar a las marcas.
     * @author Jorge Gomez
     */
    @Entity
    @Table(name = "sponsors")
    public class Patrocinador {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "name", unique = true)
        private String nombre;

        @OneToMany(mappedBy = "patrocinador", cascade = CascadeType.ALL)
        private List<Patrocinio> patrocinios = new ArrayList<>();

        public Patrocinador() {
        }

        public Patrocinador(String nombre) {
            this.nombre = nombre;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public List<Patrocinio> getPatrocinios() { return patrocinios; }
        public void setPatrocinios(List<Patrocinio> patrocinios) { this.patrocinios = patrocinios; }

        @Override
        public String toString() {
            return "Patrocinador{id=" + id + ", nombre='" + nombre + "'}";
        }
    }