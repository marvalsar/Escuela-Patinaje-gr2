package com.escuela1.v1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.escuela1.v1.Service.UserService;



@Controller
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/List")
    public String getAllUsers(Model model) {
        model.addAttribute("datosUsers", userService.getAllUsers());
        return "users";
    }
}
