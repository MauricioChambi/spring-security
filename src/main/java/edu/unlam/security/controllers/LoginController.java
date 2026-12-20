package edu.unlam.security.controllers;

import edu.unlam.security.entity.Usuario;
import edu.unlam.security.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private LoginService loginService;

    @Autowired
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public String login(@RequestParam String username) {
        Usuario usuario = this.loginService.buscarUsuario(username);
        return "Bienvenido " + usuario.getUsername() + " con rol: " + usuario.getRol();
    }
}
