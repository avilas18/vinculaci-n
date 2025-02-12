package com.ug.ec.mapper;

import com.ug.ec.domain.Catalogo;
import com.ug.ec.dto.catalogo.CatalogoDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CatalogoMapper {
    private final ModelMapper mapper = new ModelMapper();



    public List<CatalogoDto> toDtos(List<Catalogo> catalogos) {
        return catalogos.stream()
                .map(catalogo -> mapper.map(catalogo, CatalogoDto.class))
                .collect(Collectors.toList());
    }

    public Catalogo toEntity(CatalogoDto dto) {
        return mapper.map(dto, Catalogo.class);
    }

    public CatalogoDto toDto(Catalogo catalogo) {
        return mapper.map(catalogo, CatalogoDto.class);
    }
}