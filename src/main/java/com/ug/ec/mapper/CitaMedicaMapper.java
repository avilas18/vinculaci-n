package com.ug.ec.mapper;

import com.ug.ec.domain.CitaMedica;
import com.ug.ec.dto.cita_medica.CitaMedicaDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CitaMedicaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<CitaMedicaDto> toDtos(List<CitaMedica> citaMedicas) {
        return citaMedicas.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public CitaMedica toEntity(CitaMedicaDto citaMedicaDto) {
        return mapper.map(citaMedicaDto, CitaMedica.class);
    }

    public CitaMedicaDto toDto(CitaMedica citaMedica) {
        return mapper.map(citaMedica, CitaMedicaDto.class);
    }
}
