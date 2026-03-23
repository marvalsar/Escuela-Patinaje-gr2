package com.escuela1.v1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escuela1.v1.model.EstudianteModel;


@Repository
public interface EstudianteRepository extends JpaRepository<EstudianteModel, Long> {
    
}
