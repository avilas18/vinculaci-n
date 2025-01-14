package com.ug.ec.interfaces;

import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.dto.usuario.UsuarioSaveDto;

import java.util.List;

public interface IUsuario {
    List<UsuarioDto> getAll();
    UsuarioDto getById(Long id);
    UsuarioDto create(UsuarioSaveDto usuarioSaveDto);
    UsuarioDto update(UsuarioSaveDto usuarioSaveDto);
    void delete(Long id);
    UsuarioDto getByUsername(String username);
    UsuarioDto getByUsernameAndPassword(String username, String password);
    Boolean isValidatedByUsernameAndPassword(String username, String password);
    Boolean existsByUsername(String username);
}
