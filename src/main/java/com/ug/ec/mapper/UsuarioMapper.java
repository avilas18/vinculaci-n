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
                // Mapear datos de Usuario a los campos de UsuarioDto
                map(source.getEstablecimiento().getEstablecimientoSalud(), destination.getEstablecimientoSalud());
                map(source.getEstablecimiento().getInstitucionSistema(), destination.getInstitucionSistema());
                // Mapear otros campos
                map(source.getNombreUsuario(), destination.getNombreUsuario());
                map(source.getContrasena(), destination.getContrasena());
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
