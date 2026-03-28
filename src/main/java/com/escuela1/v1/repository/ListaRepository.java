package com.escuela1.v1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escuela1.v1.model.Lista;
import com.escuela1.v1.model.Usuario;

@Repository
public interface ListaRepository extends JpaRepository<Lista, Long> {

    // Buscar listas por usuario
    List<Lista> findByUsuario(Usuario usuario);

    // Buscar listas activas
    List<Lista> findByIsActive(Boolean isActive);

    // Buscar listas por usuario y estado activo
    List<Lista> findByUsuarioAndIsActive(Usuario usuario, Boolean isActive);
}