package edu.unlam.security.repository;


import edu.unlam.security.entity.Usuario;

public interface UsuarioRepository {

    Usuario buscarUsuarioUsername(String email);
    void guardarUsuario(Usuario usuario);
}
