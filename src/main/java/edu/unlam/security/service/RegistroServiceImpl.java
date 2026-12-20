package edu.unlam.security.service;

import edu.unlam.security.entity.Usuario;
import edu.unlam.security.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RegistroServiceImpl implements RegistroService{

    private UsuarioRepository usuarioRepository;
    private PasswordEncoder passwordEncoder;

    public RegistroServiceImpl(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void registrarUsuario(String username, String password, String rol) {
        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        usuario.setPassword(this.passwordEncoder.encode(password));
        usuario.setRol(rol);

        this.usuarioRepository.guardarUsuario(usuario);
    }
}
