package com.ug.ec.mapper;

import com.ug.ec.domain.Pueblo;
import com.ug.ec.dto.PuebloDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PuebloMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<PuebloDto> toPuebloDtos(List<Pueblo> pueblos) {
        return pueblos.stream()
                .map(pueblo -> mapper.map(pueblo, PuebloDto.class))
                .collect(Collectors.toList());
    }

    public Pueblo toPueblo(PuebloDto puebloDto) {
        return mapper.map(puebloDto, Pueblo.class);
    }

    public PuebloDto toPuebloDto(Pueblo pueblo) {
        return mapper.map(pueblo, PuebloDto.class);
    }
}
