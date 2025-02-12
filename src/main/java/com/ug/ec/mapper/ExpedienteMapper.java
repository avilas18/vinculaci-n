package com.ug.ec.mapper;

import com.ug.ec.domain.Empleado;
import com.ug.ec.domain.Expediente;
import com.ug.ec.dto.empleado.EmpleadoCreateDto;
import com.ug.ec.dto.empleado.EmpleadoSearchDto;
import com.ug.ec.dto.expediente.ExpedienteCreateDto;
import com.ug.ec.dto.expediente.ExpedienteDto;
import com.ug.ec.dto.expediente.ExpedienteSearchDto;
import com.ug.ec.dto.expediente.ExpedienteUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ExpedienteMapper {
    private final ModelMapper mapper = new ModelMapper();

    public ExpedienteMapper() {
        customExpedienteCreate();
        customExpedienteSearchDto();
    }

    private void customExpedienteSearchDto() {
        mapper.addMappings(new PropertyMap<Expediente, ExpedienteSearchDto>() {
            @Override
            protected void configure() {
                map(source.getPaciente().getPersona().getPrimerNombre(), destination.getPaciente().getNombre());
                map(source.getPaciente().getPersona().getPrimerApellido(), destination.getPaciente().getPrimerApellido());
                map(source.getPaciente().getPersona().getSegundoApellido(), destination.getPaciente().getSegundoApellido());
            }
        });

    }

    private void customExpedienteCreate() {
        mapper.addMappings(new PropertyMap<ExpedienteCreateDto, Expediente>() {
            @Override
            protected void configure() {
                map(source.getPaciente(), destination.getPaciente().getId());
            }
        });
    }

    public List<ExpedienteDto> toDtos(List<Expediente> expedientes) {
        return expedientes.stream()
                .map(expediente -> mapper.map(expediente, ExpedienteDto.class))
                .collect(Collectors.toList());
    }

    public ExpedienteSearchDto toSearchDto(Expediente expediente) {
        return mapper.map(expediente, ExpedienteSearchDto.class);
    }

    public ExpedienteDto toDto(Expediente expediente) {
        return mapper.map(expediente, ExpedienteDto.class);
    }

    public Expediente toEntity(ExpedienteDto dto) {
        return mapper.map(dto, Expediente.class);
    }

    public Expediente toEntity(ExpedienteCreateDto dto) {
        return mapper.map(dto, Expediente.class);
    }

    public Expediente toEntity(ExpedienteUpdateDto dto) {
        return mapper.map(dto, Expediente.class);
    }

}
