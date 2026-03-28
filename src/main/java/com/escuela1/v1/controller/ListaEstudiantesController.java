package com.escuela1.v1.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.escuela1.v1.model.Usuario;
import com.escuela1.v1.repository.UsuarioRepository;

@Controller
public class ListaEstudiantesController {

    private final UsuarioRepository usuarioRepository;

    public ListaEstudiantesController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/estudiantes/lista")
    public String mostrarListaEstudiantes(Model model) {
        List<Usuario> estudiantes = usuarioRepository.findAll();
        model.addAttribute("estudiantes", estudiantes);
        model.addAttribute("titulo", "Lista de Estudiantes");
        return "alumno/lista";
    }
}
