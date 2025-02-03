package com.ug.ec.mapper;

import com.ug.ec.domain.Provincia;
import com.ug.ec.dto.ProvinciaDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProvinciaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<ProvinciaDto> toProvinciasDtos(List<Provincia> provincias) {
        return provincias.stream()
                .map(provincia -> mapper.map(provincia, ProvinciaDto.class))
                .collect(Collectors.toList());
    }

    public Provincia toProvincia(ProvinciaDto provinciaDto) {
        return mapper.map(provinciaDto, Provincia.class);
    }

    public ProvinciaDto toProvinciaDto(Provincia provincia) {
        return mapper.map(provincia, ProvinciaDto.class);
    }
}
