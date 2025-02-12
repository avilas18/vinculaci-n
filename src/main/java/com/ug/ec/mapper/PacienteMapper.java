package com.ug.ec.mapper;

import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteCreateDto;
import com.ug.ec.dto.paciente.PacienteSearchDto;
import com.ug.ec.dto.paciente.PacienteUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PacienteMapper {
    private final ModelMapper mapper = new ModelMapper();

    public PacienteMapper() {
        // Configuración explícita del mapeo
        this.customPacienteSearchDto();
        this.customPacienteCreate();

    }

    private void customPacienteSearchDto() {
        mapper.addMappings(new PropertyMap<Paciente, PacienteSearchDto>() {
            @Override
            protected void configure() {
                // Mapear datos de Persona a los campos de PacienteSerchDto
                map(source.getPersona().getPrimerApellido(), destination.getPersona().getPrimerApellido());
                map(source.getPersona().getSegundoApellido(), destination.getPersona().getSegundoApellido());
                map(source.getPersona().getPrimerNombre(), destination.getPersona().getPrimerNombre());
                // Mapear Barrio y NacionalidadEtnica (ya está funcionando correctamente)
                map(source.getBarrio().getNombreBarrio(), destination.getBarrio().getNombreBarrio());
                map(source.getNacionalidadEtnica().getNombreNacionalidadEtnica(), destination.getNacionalidadEtnica().getNombreNacionalidadEtnica());
            }
        });
    }

    private void customPacienteCreate() {
        mapper.addMappings(new PropertyMap<PacienteCreateDto, Paciente>() {
            @Override
            protected void configure() {
                map(source.getPersona(), destination.getPersona().getId());
                map(source.getBarrio(), destination.getBarrio().getId());
                map(source.getNacionalidadEtnica(), destination.getNacionalidadEtnica().getId());
            }
        });

        mapper.addMappings(new PropertyMap<PacienteUpdateDto, Paciente>() {
            @Override
            protected void configure() {
                map(source.getPersona(), destination.getPersona().getId());
                map(source.getBarrio(), destination.getBarrio().getId());
                map(source.getNacionalidadEtnica(), destination.getNacionalidadEtnica().getId());
            }
        });
    }

    public List<PacienteDto> toDtos(List<Paciente> pacientes) {
        return pacientes.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public PacienteDto toDto(Paciente paciente) {
        return mapper.map(paciente, PacienteDto.class);
    }

    public PacienteSearchDto toSearchDto(Paciente paciente) {
        return mapper.map(paciente, PacienteSearchDto.class);
    }

    public Paciente toEntity(PacienteDto dto) {
        return mapper.map(dto, Paciente.class);
    }

    public Paciente toEntity(PacienteUpdateDto dto) {
        return mapper.map(dto, Paciente.class);
    }

    public Paciente toEntity(PacienteCreateDto dto) {
        return mapper.map(dto, Paciente.class);
    }

}
