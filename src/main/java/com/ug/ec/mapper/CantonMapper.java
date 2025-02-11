package com.ug.ec.mapper;

import com.ug.ec.domain.Canton;
import com.ug.ec.dto.canton.CantonCreateDto;
import com.ug.ec.dto.canton.CantonDto;
import com.ug.ec.dto.canton.CantonUpdateDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CantonMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<CantonDto> toDtos(List<Canton> cantones) {
        return cantones.stream()
                .map(canton -> mapper.map(canton, CantonDto.class))
                .collect(Collectors.toList());
    }
    public CantonDto toDto(Canton canton) {
        return mapper.map(canton, CantonDto.class);
    }

    public Canton toEntity(CantonDto dto) {
        return mapper.map(dto, Canton.class);
    }
    public Canton toEntity(CantonCreateDto dto) {
        return mapper.map(dto, Canton.class);
    }
    public Canton toEntity(CantonUpdateDto dto) {
        return mapper.map(dto, Canton.class);
    }
}