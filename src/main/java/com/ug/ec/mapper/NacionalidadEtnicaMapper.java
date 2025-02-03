package com.ug.ec.mapper;

import com.ug.ec.domain.NacionalidadEtnica;
import com.ug.ec.dto.NacionalidadEtnicaDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class NacionalidadEtnicaMapper {

    private final ModelMapper mapper = new ModelMapper();

    public List<NacionalidadEtnicaDto> toNacionalidadesEtnicasDtos(List<NacionalidadEtnica> nacionalidadesEtnicas) {
        return nacionalidadesEtnicas.stream()
                .map(nacionalidadEtnica -> mapper.map(nacionalidadEtnica, NacionalidadEtnicaDto.class))
                .collect(Collectors.toList());
    }

    public NacionalidadEtnica toNacionalidadEtnica(NacionalidadEtnicaDto nacionalidadEtnicaDto) {
        return mapper.map(nacionalidadEtnicaDto, NacionalidadEtnica.class);
    }

    public NacionalidadEtnicaDto toNacionalidadEtnicaDto(NacionalidadEtnica nacionalidadEtnica) {
        return mapper.map(nacionalidadEtnica, NacionalidadEtnicaDto.class);
    }
}
