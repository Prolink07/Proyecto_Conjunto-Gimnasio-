package com.app.gimnasio.model;

import java.util.List;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Actividades")
public class Actividad {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre_completo", length = 100, nullable = false, unique = true)
    private String nombre;

    @Column(name = "descripcion", length = 100)
    private String descripcion;
    @Column(name = "duracion_minutos", nullable = false)
    private Integer duracionMinutos;
    @Enumerated(EnumType.STRING)
    @Column(name = "intensidad", nullable = false)
    private Intensidad intensidad;
    @OneToMany (mappedBy = "actividad")
    private List<Sesion> sesiones;
    @ManyToMany
    @JoinTable(name = "monitor_actividad", joinColumns = @JoinColumn(name = "actividad_id"),
    inverseJoinColumns = @JoinColumn(name = "monitor_id"))
    private List<Monitor> monitores;

    public Actividad() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(Integer duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public Intensidad getIntensidad() {
        return intensidad;
    }

    public void setIntensidad(Intensidad intensidad) {
        this.intensidad = intensidad;
    }

    @Override
    public String toString() {
        return "Actividad [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", duracionMinutos="
                + duracionMinutos + ", intensidad=" + intensidad + "]";
    }

}
