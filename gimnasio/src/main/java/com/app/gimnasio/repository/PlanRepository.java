package com.app.gimnasio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.gimnasio.model.Plan;

public interface PlanRepository extends JpaRepository<Plan, Integer> {

}
