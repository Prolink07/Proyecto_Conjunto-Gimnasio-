package com.app.gimnasio.model;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "planes")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", length = 30)
    private String nombre;
    @Column(name = "cuota_mensual")
    private BigDecimal cuotaMensual;
    @Column(name = "incluye_clases")
    private boolean incluyeClases;
    @Column(name = "max_reservas")
    private Integer maxReservasSemana;
    @OneToMany (mappedBy = "plan")
    private List<Suscripcion> suscripciones;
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

    public BigDecimal getCuotaMensual() {
        return cuotaMensual;
    }

    public void setCuotaMensual(BigDecimal cuotaMensual) {
        this.cuotaMensual = cuotaMensual;
    }

    public boolean isIncluyeClases() {
        return incluyeClases;
    }

    public void setIncluyeClases(boolean incluyeClases) {
        this.incluyeClases = incluyeClases;
    }

    public Integer getMaxReservasSemana() {
        return maxReservasSemana;
    }

    public void setMaxReservasSemana(Integer maxReservasSemana) {
        this.maxReservasSemana = maxReservasSemana;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }

}
