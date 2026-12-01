package com.app.gimnasio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.gimnasio.model.Socio;

public interface SocioRepository extends JpaRepository<Socio, Integer> {

}
