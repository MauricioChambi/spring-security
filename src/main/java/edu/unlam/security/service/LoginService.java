package edu.unlam.security.service;

import edu.unlam.security.entity.Usuario;

public interface LoginService {

    Usuario buscarUsuario(String email);

}
