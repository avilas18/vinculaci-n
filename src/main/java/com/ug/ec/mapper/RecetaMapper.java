package com.ug.ec.mapper;

import com.ug.ec.domain.Receta;
import com.ug.ec.dto.RecetaDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RecetaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<RecetaDto> toRecetaDtos(List<Receta> recetas) {
        return recetas.stream()
                .map(receta -> mapper.map(receta, RecetaDto.class))
                .collect(Collectors.toList());
    }

    public Receta toReceta(RecetaDto recetaDto) {
        return mapper.map(recetaDto, Receta.class);
    }

    public RecetaDto toRecetaDto(Receta receta) {
        return mapper.map(receta, RecetaDto.class);
    }
}
