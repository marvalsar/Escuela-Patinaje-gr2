package com.escuela1.v1.repository;

import com.escuela1.v1.model.Pago;
import com.escuela1.v1.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findByAlumno(Usuario alumno);
}
