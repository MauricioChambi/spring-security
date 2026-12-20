package edu.unlam.security.controllers;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @PreAuthorize("hasRole('APRENDIZ')")
    @GetMapping("/hello")
    public String hello() {
        return "Welcome! You are successfully authenticated.";
    }
}
