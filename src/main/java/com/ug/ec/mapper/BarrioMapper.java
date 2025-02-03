package com.ug.ec.mapper;

import com.ug.ec.domain.Barrio;
import com.ug.ec.dto.BarrioDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BarrioMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<BarrioDto> toBarrioDtos(List<Barrio> barrios) {
        return barrios.stream()
                .map(barrio -> mapper.map(barrio, BarrioDto.class))
                .collect(Collectors.toList());
    }

    public Barrio toBarrio(BarrioDto barrioDto) {
        return mapper.map(barrioDto, Barrio.class);
    }

    public BarrioDto toBarrioDto(Barrio barrio) {
        return mapper.map(barrio, BarrioDto.class);
    }
}