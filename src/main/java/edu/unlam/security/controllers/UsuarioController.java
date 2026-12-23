package edu.unlam.security.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;


@RestController
public class UsuarioController {

    @PreAuthorize("hasRole('APRENDIZ')")
    @GetMapping("/perfil")
    public String bienvenidaUsuario(Principal principal) {
        return "bienvenido usuario: " + principal.getName();
    }
}
