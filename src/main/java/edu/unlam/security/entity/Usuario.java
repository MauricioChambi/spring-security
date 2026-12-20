package edu.unlam.security.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "username")
    @Getter @Setter
    private String username;
    @Column(name = "password")
    @Getter @Setter
    private String password;
    @Getter @Setter
    private String rol;
}


