package com.escuela1.v1.repository;

import com.escuela1.v1.model.Asistencia;
import com.escuela1.v1.model.ClasePatinaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {
    List<Asistencia> findByClase(ClasePatinaje clase);
}
