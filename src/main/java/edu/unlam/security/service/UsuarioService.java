package edu.unlam.security.service;

import edu.unlam.security.entity.Usuario;
import edu.unlam.security.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void guardarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setUsername("nando");
        String password = passwordEncoder.encode("delgado");
        usuario.setPassword(password);
        usuarioRepository.save(usuario);
    }
}
