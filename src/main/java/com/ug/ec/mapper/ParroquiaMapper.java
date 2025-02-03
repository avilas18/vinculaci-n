package com.ug.ec.mapper;

import com.ug.ec.domain.Parroquia;
import com.ug.ec.dto.ParroquiaDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ParroquiaMapper {

    private final ModelMapper mapper = new ModelMapper();

    public List<ParroquiaDto> toParroquiasDtos(List<Parroquia> parroquias) {
        return parroquias.stream()
                .map(parroquia -> mapper.map(parroquia, ParroquiaDto.class))
                .collect(Collectors.toList());
    }

    public Parroquia toParroquia(ParroquiaDto parroquiaDto) {
        return mapper.map(parroquiaDto, Parroquia.class);
    }

    public ParroquiaDto toParroquiaDto(Parroquia parroquia) {
        return mapper.map(parroquia, ParroquiaDto.class);
    }
}
