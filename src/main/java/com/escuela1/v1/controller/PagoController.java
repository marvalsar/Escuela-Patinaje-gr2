package com.escuela1.v1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/alumno/pagos")
public class PagoController {

    @GetMapping
    public String historiaPagos(Model model) {
        model.addAttribute("titulo", "Historial de Pagos y Facturación");
        return "alumno/pagos";
    }
}
