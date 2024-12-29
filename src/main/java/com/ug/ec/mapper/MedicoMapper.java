package com.ug.ec.mapper;

import com.ug.ec.domain.Medico;
import com.ug.ec.dto.medico.MedicoDto;
import com.ug.ec.dto.medico.MedicoSaveDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MedicoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public MedicoMapper() {
        // Configuración explícita del mapeo
        mapper.addMappings(new PropertyMap<Medico, MedicoDto>() {
            @Override
            protected void configure() {
                // Mapear datos de Persona a los campos de PacienteDto
                map(source.getPersona().getPrimerApellido(), destination.getPrimerApellido());
                map(source.getPersona().getSegundoApellido(), destination.getSegundoApellido());
                map(source.getPersona().getPrimerNombre(), destination.getPrimerNombre());
                map(source.getPersona().getCedula(), destination.getCedula());
                map(source.getPersona().getEstado(), destination.getEstado());
                // Mapear Usuario (ya está funcionando correctamente)
                map(source.getUsuario().getNombreUsuario(), destination.getNombreUsuario());
                // Mapear otros campos
                map(source.getEspecialidad(), destination.getEspecialidad());
            }
        });
    }

    public List<MedicoDto> toMedicosDtos(List<Medico> medicos) {
        return medicos.stream()
                .map(this::toMedicoDto)
                .collect(Collectors.toList());
    }

    public Medico toMedico(MedicoSaveDto medicoSaveDto) {
        return mapper.map(medicoSaveDto, Medico.class);
    }

    public MedicoDto toMedicoDto(Medico medico) {
        return mapper.map(medico, MedicoDto.class);
    }
}
