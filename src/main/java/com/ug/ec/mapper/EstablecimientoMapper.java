package com.ug.ec.mapper;

import com.ug.ec.domain.Establecimiento;
import com.ug.ec.dto.EstablecimientoDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EstablecimientoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<EstablecimientoDto> toEstablecimientoDtos(List<Establecimiento> establecimientos) {
        return establecimientos.stream()
                .map(establecimiento -> mapper.map(establecimiento, EstablecimientoDto.class))
                .collect(Collectors.toList());
    }

    public Establecimiento toEstablecimiento(EstablecimientoDto establecimientoDto) {
        return mapper.map(establecimientoDto, Establecimiento.class);
    }

    public EstablecimientoDto toEstablecimientoDto(Establecimiento establecimiento) {
        return mapper.map(establecimiento, EstablecimientoDto.class);
    }
}
