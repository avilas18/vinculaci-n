package com.ug.ec.service;

import com.ug.ec.dao.EstablecimientoDao;
import com.ug.ec.dao.RolDao;
import com.ug.ec.dao.UsuarioDao;
import com.ug.ec.domain.Establecimiento;
import com.ug.ec.domain.Rol;
import com.ug.ec.domain.Usuario;
import com.ug.ec.dto.establecimiento.EstablecimientoDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.dto.usuario.UsuarioCreateDto;
import com.ug.ec.dto.usuario.UsuarioUpdateDto;
import com.ug.ec.interfaces.IUsuario;
import com.ug.ec.mapper.EstablecimientoMapper;
import com.ug.ec.mapper.UsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UsuarioService implements IUsuario {
    @Autowired
    private UsuarioDao usuarioDao;
    @Autowired
    private RolDao rolDao;
    @Autowired
    private EstablecimientoDao establecimientoDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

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
    public UsuarioDto create(UsuarioCreateDto usuarioCreateDto) {
        Set<Rol> roles = new HashSet<>();

        // BUSCAMOS LAS RELACIONES ESTABLECIMIENTO - ROLES
        usuarioCreateDto.getRoles().forEach(
                rol -> roles.add(rolDao.findById(rol).orElse(null))
        );

        Establecimiento establecimiento = establecimientoDao.findById(
                usuarioCreateDto.getEstablecimiento()
        ).orElse(null);

        // MAPEAMOS USUARIO SAVE DTO A ENTIDAD USUARIO
        Usuario usuario = usuarioMapper.toUsuario(usuarioCreateDto);

        // SETEAMOS LA CONTRASENA ENCRIPTADA
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        // SETEAMOS LOS ROLES
        usuario.setRoles(roles);

        // SETEAMOS LAS RELACIONES ESTABLECIMIENTO
        usuario.setEstablecimiento(establecimiento);

        // SETEAMOS CONFIGURACIONES POR DEFECTO
        usuario.setEnabled(true);
        usuario.setAccountNoExpired(true);
        usuario.setAccountNoLocked(true);
        usuario.setCredentialNoExpired(true);

        // GUARDAMOS EL NUEVO USUARIO
        Usuario newUsuario = usuarioDao.save(usuario);

        // RETORNAMOS EL USUARIO MAPEADO
        return usuarioMapper.toUsuarioDto(newUsuario);
    }

    @Override
    @Transactional
    public UsuarioDto update(UsuarioUpdateDto dto) {
//        Set<Rol> roles = new HashSet<>();
//        boolean isPresent = usuarioDao.findById(usuarioCreateDto.getId()).isPresent();
//
//        if(!isPresent) return null;
//
//        Usuario usuario = usuarioMapper.toUsuario(usuarioCreateDto);
//
//        // SETEAMOS LA CONTRASENA ENCRIPTADA
//        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
//
//        // BUSCAMOS RELACIONES
//        Establecimiento establecimiento = establecimientoDao.findById(
//                usuarioCreateDto.getEstablecimiento()
//        ).orElse(null);
//
//        usuario.setRoles(roles);
//
//        usuarioCreateDto.getRoles().forEach(
//                rol -> roles.add(rolDao.findById(rol).orElse(null))
//        );
//
//        // ASIGNAMOS RELACIONES SI ESTAN PRESENTES
//        if (establecimiento != null) {
////            EstablecimientoDto establecimientoDto = usuarioCreateDto.getEstablecimiento();
////            usuario.setEstablecimiento(establecimientoMapper.toEntity(establecimiento));
//        }
//
//        Usuario usuarioUpdate = usuarioDao.save(usuario);
//
//        return usuarioMapper.toUsuarioDto(usuarioUpdate);
        return null;
    }

    @Override
    public void delete(Long id) {
        Usuario usuario = usuarioDao.findById(id).orElse(null);

        if (usuario == null) return;

        usuarioDao.delete(usuario);
    }

    @Override
    public UsuarioDto getByUsername(String username) {
        Usuario usuario = usuarioDao.findByUsername(username)
                .orElse(null);

        if(usuario == null) return null;

        return usuarioMapper.toUsuarioDto(usuario);

    }

    @Override
    public UsuarioDto getByUsernameAndPassword(String username, String password) {
        Usuario usuario = usuarioDao.findByUsernameAndPassword(username, password)
                .orElse(null);

        if(usuario == null) return null;

        return usuarioMapper.toUsuarioDto(usuario);

    }

    @Override
    public Boolean isValidatedByUsernameAndPassword(String username, String password) {
        return usuarioDao.findByUsernameAndPassword(username, password)
                .isPresent();
    }

    @Override
    public Boolean existsByUsername(String username) {
        return usuarioDao.existsByUsername(username);
    }
}
