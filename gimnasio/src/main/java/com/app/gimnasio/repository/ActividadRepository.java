package com.app.gimnasio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.gimnasio.model.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {

}
