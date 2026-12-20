package edu.unlam.security.controllers;

import edu.unlam.security.service.RegistroService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegistroController {

    private RegistroService registroService;

    @Autowired
    public RegistroController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @GetMapping("/registro")
    public String registro(@RequestParam String username, @RequestParam String password, @RequestParam String rol) {
        this.registroService.registrarUsuario(username, password, rol);
        return "usuario registrado";
    }
}
