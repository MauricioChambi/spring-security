package edu.unlam.security.repository;

import edu.unlam.security.entity.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class UsuarioRepositortyImpl implements UsuarioRepository{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Usuario buscarUsuarioUsername(String username) {
        return entityManager.createQuery("SELECT a FROM Usuario a WHERE a.username = :username", Usuario.class)
                .setParameter("username", username)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public void guardarUsuario(Usuario usuario) {
        entityManager.persist(usuario);
    }


}
