package com.app.gimnasio.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "monitores")
public class Monitor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre_completo", length = 100, nullable = false)
    private String nombre;
    @Column(name = "apellidos", length = 100, nullable = false)
    private String apellidos;
    @ManyToMany
    @JoinTable (name = "monitor_actividad", joinColumns = @JoinColumn(name = "monitor_id"), 
    inverseJoinColumns = @JoinColumn(name = "actividad_id"))
    private List<Actividad> actividades;

    @OneToMany (mappedBy = "monitor")
    private List<Sesion> sesiones;

    public Monitor() {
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

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    @Override
    public String toString() {
        return "Monitor [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + "]";
    }

}
