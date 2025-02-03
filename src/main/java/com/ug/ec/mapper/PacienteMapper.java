package com.ug.ec.mapper;

import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteSaveDto;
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
        mapper.addMappings(new PropertyMap<Paciente, PacienteDto>() {
            @Override
            protected void configure() {
                // Mapear datos de Persona a los campos de MedicoDto
                map(source.getPersona().getPrimerApellido(), destination.getPrimerApellido());
                map(source.getPersona().getSegundoApellido(), destination.getSegundoApellido());
                map(source.getPersona().getPrimerNombre(), destination.getPrimerNombre());
                map(source.getPersona().getCedula(), destination.getCedula());
                // Mapear Barrio y NacionalidadEtnica (ya está funcionando correctamente)
                map(source.getBarrio().getNombreBarrio(), destination.getNombreBarrio());
                map(source.getNacionalidadEtnica().getNombreNacionalidadEtnica(), destination.getNombreNacionalidadEtnica());
                // Mapear otros campos
                map(source.getCondicionEdad(), destination.getCondicionEdad());
                map(source.getCallePrincipal(), destination.getCallePrincipal());
                map(source.getCalleSecundaria(), destination.getCalleSecundaria());
                map(source.getReferenciaLugar(), destination.getReferenciaLugar());
            }
        });
    }

    public List<PacienteDto> toPacientesDtos(List<Paciente> pacientes) {
        return pacientes.stream()
                .map(this::toPacienteDto)
                .collect(Collectors.toList());
    }

    public Paciente toPaciente(PacienteSaveDto pacienteSaveDto) {
        return mapper.map(pacienteSaveDto, Paciente.class);
    }

    public Paciente toPaciente(PacienteDto pacienteDto) {
        return mapper.map(pacienteDto, Paciente.class);
    }

    public PacienteDto toPacienteDto(Paciente paciente) {
        return mapper.map(paciente, PacienteDto.class);
    }

}
