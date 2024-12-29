package com.ug.ec.mapper;

import com.ug.ec.domain.RegistroAdmision;
import com.ug.ec.dto.RegistroAdmisionDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RegistroAdmisionMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<RegistroAdmisionDto> toRegistroAdmisionDtos(List<RegistroAdmision> registros) {
        return registros.stream()
                .map(registro -> mapper.map(registro, RegistroAdmisionDto.class))
                .collect(Collectors.toList());
    }

    public RegistroAdmision toRegistroAdmision(RegistroAdmisionDto registroDto) {
        return mapper.map(registroDto, RegistroAdmision.class);
    }

    public RegistroAdmisionDto toRegistroAdmisionDto(RegistroAdmision registro) {
        return mapper.map(registro, RegistroAdmisionDto.class);
    }
}
