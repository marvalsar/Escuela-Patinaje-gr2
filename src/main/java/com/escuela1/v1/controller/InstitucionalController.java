package com.escuela1.v1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InstitucionalController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/nosotros")
    public String nosotros() {
        return "nosotros"; // Vista por implementar
    }

    @GetMapping("/servicios")
    public String servicios() {
        return "servicios"; // Vista por implementar
    }
}
