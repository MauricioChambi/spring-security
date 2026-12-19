package edu.unlam.security.security;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class SecurityConfig {

    //la arquitectura de spring security es poder validar fases de una peticion http, antes que llegue al controlador
    //Una de esas, es el authentication e authorization, estos indican que si ¿quien es el que quiere entrar a esa peticion?
    //y la otra pregunta ¿quien es el que esta mandando esa peticion?

    //segunda fase, son los SecurityFilterChain, este implementa filtros que la peticion debe pasar antes de llegar al controlador

    //tercera fase, SecurityContextHolder, quien se encarga de guardar la autenticacion de quien es el que esta mandando
    //la peticion http, dento de esta fase se encuentra metodo


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
