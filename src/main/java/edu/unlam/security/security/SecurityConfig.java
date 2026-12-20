package edu.unlam.security.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity //Habilita @PreAuthorize en los controller y services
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

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // Desactivado para APIs REST
                .authorizeHttpRequests(auth -> auth
                        // Rutas públicas (sin autenticación)
                        .requestMatchers("/registro", "/login").permitAll()
                        // Todo lo demás requiere estar autenticado
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .build();
    }
}
