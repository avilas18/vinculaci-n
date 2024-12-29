package com.ug.ec.mapper;

import com.ug.ec.domain.Persona;
import com.ug.ec.dto.PersonaDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PersonaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<PersonaDto> toPersonasDtos(List<Persona> personas) {
        return personas.stream()
                .map(persona -> mapper.map(persona, PersonaDto.class))
                .collect(Collectors.toList());
    }

    public Persona toPersona(PersonaDto personaDto) {
        return mapper.map(personaDto, Persona.class);
    }

    public PersonaDto toPersonaDto(Persona persona) {
        return mapper.map(persona, PersonaDto.class);
    }
}
