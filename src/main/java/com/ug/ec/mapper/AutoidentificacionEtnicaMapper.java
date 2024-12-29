package com.ug.ec.mapper;

import com.ug.ec.domain.AutoidentificacionEtnica;
import com.ug.ec.dto.AutoidentificacionEtnicaDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AutoidentificacionEtnicaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<AutoidentificacionEtnicaDto> toAutoidentificacionEtnicaDtos(List<AutoidentificacionEtnica> autoidentificaciones) {
        return autoidentificaciones.stream()
                .map(autoidentificacion -> mapper.map(autoidentificacion, AutoidentificacionEtnicaDto.class))
                .collect(Collectors.toList());
    }

    public AutoidentificacionEtnica toAutoidentificacionEtnica(AutoidentificacionEtnicaDto autoidentificacionEtnicaDto) {
        return mapper.map(autoidentificacionEtnicaDto, AutoidentificacionEtnica.class);
    }

    public AutoidentificacionEtnicaDto toAutoidentificacionEtnicaDto(AutoidentificacionEtnica autoidentificacionEtnica) {
        return mapper.map(autoidentificacionEtnica, AutoidentificacionEtnicaDto.class);
    }
}