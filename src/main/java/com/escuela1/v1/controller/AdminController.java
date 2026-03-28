package com.escuela1.v1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // La lógica de negocio será delegada a un AdminService o equivalente
        // para buscar instructores y clases, respetando la separación de capas MVC
        model.addAttribute("titulo", "Panel de Administración");
        return "admin/dashboard";
    }
}
