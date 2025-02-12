package com.ug.ec.mapper;

import com.ug.ec.domain.Provincia;
import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.dto.provincia.ProvinciaNameDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProvinciaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<ProvinciaDto> toDtos(List<Provincia> provincias) {
        return provincias.stream()
                .map(provincia -> mapper.map(provincia, ProvinciaDto.class))
                .collect(Collectors.toList());
    }

    public ProvinciaDto toDto(Provincia provincia) {
        return mapper.map(provincia, ProvinciaDto.class);
    }
    public ProvinciaNameDto toSearchDto(Provincia provincia) {
        return mapper.map(provincia, ProvinciaNameDto.class);
    }

    public Provincia toEntity(ProvinciaDto dto) {
        return mapper.map(dto, Provincia.class);
    }
}
