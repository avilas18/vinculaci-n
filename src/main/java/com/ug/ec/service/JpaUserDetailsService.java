package com.ug.ec.service;

import com.ug.ec.dao.UsuarioDao;
import com.ug.ec.domain.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JpaUserDetailsService implements UserDetailsService {
    @Autowired
    private UsuarioDao usuarioDao;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Usuario> userOptional = usuarioDao.findByNombreUsuario(username);

        Usuario user = userOptional.orElseThrow(
                () -> new UsernameNotFoundException(String.format("El usuario %s no existe", username))
        );

        List<GrantedAuthority> authorities = new ArrayList<>();

        user.getRoles().forEach(rol -> authorities.add(new SimpleGrantedAuthority(
                "ROLE_".concat(String.valueOf(rol.getName()))
        )));

        user.getRoles().stream().flatMap(role -> role.getPermisos().stream())
                .forEach(permiso -> authorities.add(new SimpleGrantedAuthority(permiso.getName())));

        return new org.springframework.security.core.userdetails.User(
                user.getNombreUsuario(),
                user.getContrasena(),
                user.isEnabled(),
                user.isAccountNoExpired(),
                user.isCredentialNoExpired(),
                user.isAccountNoLocked(),
                authorities
        );
    }
}
