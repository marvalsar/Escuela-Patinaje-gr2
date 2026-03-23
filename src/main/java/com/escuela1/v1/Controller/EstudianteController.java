package com.escuela1.v1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.escuela1.v1.service.EstudianteService;



@Controller
@RequestMapping("/estudiantes")

public class EstudianteController {
    @Autowired
    private EstudianteService estudianteService;

    @GetMapping("/list")
    public String getAllEstudiantes(Model model) {
        model.addAttribute("datosEstudiantes", estudianteService.getAllEstudiantes());
        return "listaestudiantes";
    }
}
