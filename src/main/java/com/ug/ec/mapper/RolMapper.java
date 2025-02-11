package com.ug.ec.mapper;

import com.ug.ec.domain.Rol;
import com.ug.ec.dto.rol.RolDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RolMapper {

    private final ModelMapper mapper = new ModelMapper();

    public List<RolDto> toRolesDtos(List<Rol> roles) {
        return roles.stream()
                .map(rol -> mapper.map(rol, RolDto.class))
                .collect(Collectors.toList());
    }

    public Rol toRol(RolDto rolDto) {
        return mapper.map(rolDto, Rol.class);
    }

    public RolDto toRolDto(Rol rol) {
        return mapper.map(rol, RolDto.class);
    }
}
