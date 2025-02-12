package com.ug.ec.mapper;

import com.ug.ec.domain.RegistroCambio;
import com.ug.ec.dto.registro_cambio.RegistroCambioDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RegistroCambioMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<RegistroCambioDto> toRegistroCambioDtos(List<RegistroCambio> registros) {
        return registros.stream()
                .map(registro -> mapper.map(registro, RegistroCambioDto.class))
                .collect(Collectors.toList());
    }

    public RegistroCambio toRegistroCambio(RegistroCambioDto registroDto) {
        return mapper.map(registroDto, RegistroCambio.class);
    }

    public RegistroCambioDto toRegistroCambioDto(RegistroCambio registro) {
        return mapper.map(registro, RegistroCambioDto.class);
    }
}
