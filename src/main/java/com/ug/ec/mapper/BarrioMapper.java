package com.ug.ec.mapper;

import com.ug.ec.domain.Barrio;
import com.ug.ec.dto.barrio.BarrioCreateDto;
import com.ug.ec.dto.barrio.BarrioDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BarrioMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<BarrioDto> toDtos(List<Barrio> barrios) {
        return barrios.stream()
                .map(barrio -> mapper.map(barrio, BarrioDto.class))
                .collect(Collectors.toList());
    }

    public BarrioDto toDto(Barrio barrio) {
        return mapper.map(barrio, BarrioDto.class);
    }

    public Barrio toEntity(BarrioDto dto) {
        return mapper.map(dto, Barrio.class);
    }

    public Barrio toEntity(BarrioCreateDto dto) {
        return mapper.map(dto, Barrio.class);
    }

}