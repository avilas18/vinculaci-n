package com.ug.ec.mapper;

import com.ug.ec.domain.Permiso;
import com.ug.ec.dto.permiso.PermisoDto;
import com.ug.ec.dto.permiso.PermisoNameDto;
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

    public Permiso toEntity(PermisoDto dto) {
        return mapper.map(dto, Permiso.class);
    }

    public PermisoDto toDto(Permiso permiso) {
        return mapper.map(permiso, PermisoDto.class);
    }

    public PermisoNameDto toSearchDto(Permiso permiso) {
        return mapper.map(permiso, PermisoNameDto.class);
    }
}
