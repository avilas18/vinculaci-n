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

    public List<CitaMedicaDto> toCitaMedicaDtos(List<CitaMedica> citaMedicas) {
        return citaMedicas.stream()
                .map(this::toCitaMedicaDto)
                .collect(Collectors.toList());
    }

    public CitaMedica toCitaMedica(CitaMedicaDto citaMedicaDto) {
        return mapper.map(citaMedicaDto, CitaMedica.class);
    }

    public CitaMedicaDto toCitaMedicaDto(CitaMedica citaMedica) {
        return mapper.map(citaMedica, CitaMedicaDto.class);
    }
}
