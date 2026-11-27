package es.daw.bibliotecajdbc.repository;


import es.daw.bibliotecajdbc.model.Usuario;

import java.util.Optional;

public interface UsuarioRepository {

    Optional<Usuario> findByUsername(String username);
}