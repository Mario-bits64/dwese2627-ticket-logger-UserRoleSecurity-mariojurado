package org.iesalixar.daw2.dwese2627_ud04_examen.controllers;

import ch.qos.logback.core.model.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login(Model model) {
        return "views/login/login"; // Redirige a una plantilla personalizada de login
    }
}
