package com.ug.ec.mapper;

import com.ug.ec.domain.AgendamientoCita;
import com.ug.ec.domain.AutoidentificacionEtnica;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaSearchDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaCreateDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaSearchDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AutoidentificacionEtnicaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public AutoidentificacionEtnicaMapper() {
        this.customIdentidadEtnicaSearchDto();
    }

    private void customIdentidadEtnicaSearchDto() {
        mapper.addMappings(new PropertyMap<AutoidentificacionEtnica, IdentidadEtnicaSearchDto>() {
            @Override
            protected void configure() {
                map(source.getPaciente().getPersona().getPrimerNombre(), destination.getPaciente().getNombre());
                map(source.getPaciente().getPersona().getPrimerApellido(), destination.getPaciente().getPrimerApellido());
                map(source.getPaciente().getPersona().getSegundoApellido(), destination.getPaciente().getSegundoApellido());
            }
        });
    }

    public List<IdentidadEtnicaDto> toDtos(List<AutoidentificacionEtnica> autoidentificaciones) {
        return autoidentificaciones.stream()
                .map(autoidentificacion -> mapper.map(autoidentificacion, IdentidadEtnicaDto.class))
                .collect(Collectors.toList());
    }

    public IdentidadEtnicaDto toDto(AutoidentificacionEtnica identificacionEtnica) {
        return mapper.map(identificacionEtnica, IdentidadEtnicaDto.class);
    }

    public IdentidadEtnicaSearchDto toSearchDto(AutoidentificacionEtnica identificacionEtnica) {
        return mapper.map(identificacionEtnica, IdentidadEtnicaSearchDto.class);
    }

    public AutoidentificacionEtnica toEntity(IdentidadEtnicaDto dto) {
        return mapper.map(dto, AutoidentificacionEtnica.class);
    }

    public AutoidentificacionEtnica toEntity(IdentidadEtnicaCreateDto dto) {
        return mapper.map(dto, AutoidentificacionEtnica.class);
    }

    public AutoidentificacionEtnica toEntity(IdentidadEtnicaUpdateDto dto) {
        return mapper.map(dto, AutoidentificacionEtnica.class);
    }
}