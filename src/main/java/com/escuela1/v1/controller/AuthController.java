package com.escuela1.v1.controller;

import com.escuela1.v1.model.Usuario;
import com.escuela1.v1.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "auth/registro";
    }

    @PostMapping("/registro")
    public String procesarRegistro(@ModelAttribute("usuario") Usuario usuario, Model model) {
        try {
            usuarioService.registrarAspirante(usuario);
            model.addAttribute("exito", "¡Registro completado exitosamente! Ya eres parte de Roller Speed.");
            model.addAttribute("usuario", new Usuario());
            return "auth/registro";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "auth/registro";
        }
    }
}
