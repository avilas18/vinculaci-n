package com.ug.ec.mapper;

import com.ug.ec.domain.Permiso;
import com.ug.ec.dto.PermisoDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PermisoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<PermisoDto> toPermisosDtos(List<Permiso> permisos) {
        return permisos.stream()
                .map(permiso -> mapper.map(permiso, PermisoDto.class))
                .collect(Collectors.toList());
    }

    public Permiso toPermiso(PermisoDto permisoDto) {
        return mapper.map(permisoDto, Permiso.class);
    }

    public PermisoDto toPermisoDto(Permiso permiso) {
        return mapper.map(permiso, PermisoDto.class);
    }
}
