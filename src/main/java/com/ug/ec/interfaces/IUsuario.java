package com.ug.ec.interfaces;

import com.ug.ec.domain.Usuario;
import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.dto.usuario.UsuarioSaveDto;

import java.util.List;
import java.util.Optional;

public interface IUsuario {
    List<UsuarioDto> getAll();
    UsuarioDto getById(Long id);
    UsuarioDto create(UsuarioSaveDto usuarioSaveDto);
    UsuarioDto update(UsuarioSaveDto usuarioSaveDto);
    void delete(Long id);
    Optional<Usuario> getByUsername(String username);
    Optional<Usuario> getByUsernameAndPassword(String username, String password);
    Boolean isValidatedByUsernameAndPassword(String username, String password);
    Boolean existsByUsername(String username);
}
