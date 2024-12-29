package com.ug.ec.service;

import com.ug.ec.dao.EstablecimientoDao;
import com.ug.ec.dao.UsuarioDao;
import com.ug.ec.domain.Establecimiento;
import com.ug.ec.domain.Usuario;
import com.ug.ec.dto.EstablecimientoDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.dto.usuario.UsuarioSaveDto;
import com.ug.ec.interfaces.IUsuario;
import com.ug.ec.mapper.EstablecimientoMapper;
import com.ug.ec.mapper.UsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements IUsuario {
    @Autowired
    private UsuarioDao usuarioDao;
    @Autowired
    private EstablecimientoDao establecimientoDao;

//    @Autowired
//    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioMapper usuarioMapper;
    @Autowired
    private EstablecimientoMapper establecimientoMapper;

    @Override
    public List<UsuarioDto> getAll() {
        List<Usuario> usuarios = usuarioDao.findAll();

        if(usuarios.isEmpty()) return null;

        return usuarioMapper.toUsuariosDtos(usuarios);
    }

    @Override
    public UsuarioDto getById(Long id) {
        Usuario usuario = usuarioDao.findById(id)
                .orElse(null);

        if(usuario == null) return null;

        return usuarioMapper.toUsuarioDto(usuario);
    }

    @Override
    @Transactional
    public UsuarioDto create(UsuarioSaveDto usuarioSaveDto) {
        // BUSCAMOS LAS RELACIONES
        Establecimiento establecimiento = establecimientoDao.findById(
                usuarioSaveDto.getEstablecimiento().getId()
        ).orElse(null);

        // MAPEAMOS USUARIO SAVE DTO A ENTIDAD USUARIO
        Usuario usuario = usuarioMapper.toUsuario(usuarioSaveDto);

        // SETEAMOS LA CONTRASENA ENCRIPTADA
//        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));

        // SETEAMOS LAS RELACIONES ESTABLECIMIENTO
        usuario.setEstablecimiento(establecimiento);

        // GUARDAMOS EL NUEVO USUARIO
        Usuario newUsuario = usuarioDao.save(usuario);

        // RETORNAMOS EL USUARIO MAPEADO
        return usuarioMapper.toUsuarioDto(newUsuario);
    }

    @Override
    @Transactional
    public UsuarioDto update(UsuarioSaveDto usuarioSaveDto) {
        boolean isPresent = usuarioDao.findById(usuarioSaveDto.getId()).isPresent();

        if(!isPresent) return null;

        Usuario usuario = usuarioMapper.toUsuario(usuarioSaveDto);

        // SETEAMOS LA CONTRASENA ENCRIPTADA
//        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));

        // BUSCAMOS RELACIONES
        Establecimiento establecimiento = establecimientoDao.findById(
                usuarioSaveDto.getEstablecimiento().getId()
        ).orElse(null);

        // ASIGNAMOS RELACIONES SI ESTAN PRESENTES
        if (establecimiento != null) {
            EstablecimientoDto establecimientoDto = usuarioSaveDto.getEstablecimiento();
            usuario.setEstablecimiento(establecimientoMapper.toEstablecimiento(establecimientoDto));
        }

        Usuario usuarioUpdate = usuarioDao.save(usuario);

        return usuarioMapper.toUsuarioDto(usuarioUpdate);
    }

    @Override
    public void delete(Long id) {
        Usuario usuario = usuarioDao.findById(id).orElse(null);

        if (usuario == null) return;

        usuarioDao.delete(usuario);
    }

    @Override
    public Optional<Usuario> getByUsername(String username) {
        return Optional.empty();
    }

    @Override
    public Optional<Usuario> getByUsernameAndPassword(String username, String password) {
        return Optional.empty();
    }

    @Override
    public Boolean isValidatedByUsernameAndPassword(String username, String password) {
        return null;
    }

    @Override
    public Boolean existsByUsername(String username) {
        return null;
    }
}
