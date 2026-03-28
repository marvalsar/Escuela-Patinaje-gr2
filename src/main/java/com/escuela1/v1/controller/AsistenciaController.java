package com.escuela1.v1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/instructor/asistencia")
public class AsistenciaController {

    @GetMapping
    public String marcarAsistencia(Model model) {
        model.addAttribute("titulo", "Toma de Asistencia a Clases");
        return "instructor/asistencia";
    }
}
