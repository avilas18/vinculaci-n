package com.ug.ec.mapper;

import com.ug.ec.domain.Usuario;
import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.dto.usuario.UsuarioSaveDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UsuarioMapper {
    private final ModelMapper mapper = new ModelMapper();

    public UsuarioMapper() {
        // Configuración explícita del mapeo
        mapper.addMappings(new PropertyMap<Usuario, UsuarioDto>() {
            @Override
            protected void configure() {
                // Mapear campos de Establecimiento
                map(source.getEstablecimiento().getEstablecimientoSalud(), destination.getEstablecimientoSalud());
                map(source.getEstablecimiento().getInstitucionSistema(), destination.getInstitucionSistema());
                // Mapear campos de Usuario
                map(source.getUsername(), destination.getUsername());
                map(source.getPassword(), destination.getPassword());
                // Mapear campos de Rol
                map(source.getRoles(), destination.getRoles());
            }
        });
    }

    public List<UsuarioDto> toUsuariosDtos(List<Usuario> usuarios) {
        return usuarios.stream()
                .map(this::toUsuarioDto)
                .collect(Collectors.toList());
    }

    public Usuario toUsuario(UsuarioSaveDto usuarioSaveDto) {
        return mapper.map(usuarioSaveDto, Usuario.class);
    }

    public Usuario toUsuario(UsuarioDto usuarioDto) {
        return mapper.map(usuarioDto, Usuario.class);
    }

    public UsuarioDto toUsuarioDto(Usuario usuario) {
        return mapper.map(usuario, UsuarioDto.class);
    }
}
