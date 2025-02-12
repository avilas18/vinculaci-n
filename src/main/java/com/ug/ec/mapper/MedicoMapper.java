package com.ug.ec.mapper;

import com.ug.ec.domain.Medico;
import com.ug.ec.dto.medico.*;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MedicoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public MedicoMapper() {
        this.customMedicoCreate();
        this.customMedicoSearchDto();
        this.customMedicoNamesDto();
    }

    private void customMedicoNamesDto() {
        mapper.addMappings(new PropertyMap<Medico, MedicoNameDto>() {
            @Override
            protected void configure() {
                map(source.getPersona().getPrimerNombre(), destination.getNombre());
                map(source.getPersona().getPrimerApellido(), destination.getPrimerApellido());
                map(source.getPersona().getSegundoApellido(), destination.getSegundoApellido());
            }
        });
    }

    private void customMedicoSearchDto() {
        mapper.addMappings(new PropertyMap<Medico, MedicoSearchDto>() {
            @Override
            protected void configure() {
                map(source.getPersona().getPrimerNombre(), destination.getPersona().getPrimerNombre());
                map(source.getPersona().getPrimerApellido(), destination.getPersona().getPrimerApellido());
                map(source.getPersona().getSegundoApellido(), destination.getPersona().getSegundoApellido());

                map(source.getUsuario().getUsername(), destination.getUsuario().getUsername());
            }
        });

    }

    private void customMedicoCreate() {
        mapper.addMappings(new PropertyMap<MedicoCreateDto, Medico>() {
            @Override
            protected void configure() {
                map(source.getUsuario(), destination.getUsuario().getId());
                map(source.getPersona(), destination.getPersona().getId());
            }
        });
    }

    public List<MedicoDto> toDtos(List<Medico> medicos) {
        return medicos.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public MedicoDto toDto(Medico medico) {
        return mapper.map(medico, MedicoDto.class);
    }
    public MedicoSearchDto toSearchDto(Medico medico) {
        return mapper.map(medico, MedicoSearchDto.class);
    }

    public Medico toEntity(MedicoCreateDto dto) {
        return mapper.map(dto, Medico.class);
    }
    public Medico toEntity(MedicoDto dto) {
        return mapper.map(dto, Medico.class);
    }
    public Medico toEntity(MedicoUpdateDto dto) {
        return mapper.map(dto, Medico.class);
    }

}
