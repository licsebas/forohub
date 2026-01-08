package com.alura.forohub.domain.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository <Usuario,Long> {
    Optional<Usuario> findByCorreoElectronico(String correoElectronico);

    Optional<Object> findByUsername(String username);
}
