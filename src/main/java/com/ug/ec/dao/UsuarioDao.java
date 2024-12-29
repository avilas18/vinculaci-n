package com.ug.ec.dao;

import com.ug.ec.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioDao extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByNombreUsuario(String nombreUsuario);
    Optional<Usuario> findByNombreUsuarioAndContrasena(String nombreUsuario, String contrasena);
    Boolean existsByNombreUsuario(String nombreUsuario);
}
