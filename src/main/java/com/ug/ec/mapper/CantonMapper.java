package com.ug.ec.mapper;

import com.ug.ec.domain.Canton;
import com.ug.ec.dto.CantonDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CantonMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<CantonDto> toCantonDtos(List<Canton> cantones) {
        return cantones.stream()
                .map(canton -> mapper.map(canton, CantonDto.class))
                .collect(Collectors.toList());
    }

    public Canton toCanton(CantonDto cantonDto) {
        return mapper.map(cantonDto, Canton.class);
    }

    public CantonDto toCantonDto(Canton canton) {
        return mapper.map(canton, CantonDto.class);
    }
}