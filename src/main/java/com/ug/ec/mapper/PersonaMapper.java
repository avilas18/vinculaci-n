package com.ug.ec.mapper;

import com.ug.ec.domain.Persona;
import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.persona.PersonaSearchDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PersonaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<PersonaDto> toDtos(List<Persona> personas) {
        return personas.stream()
                .map(persona -> mapper.map(persona, PersonaDto.class))
                .collect(Collectors.toList());
    }

    public PersonaDto toDto(Persona persona) {
        return mapper.map(persona, PersonaDto.class);
    }
    public PersonaSearchDto toSearchDto(Persona persona) {
        return mapper.map(persona, PersonaSearchDto.class);
    }

    public Persona toEntity(PersonaDto dto) {
        return mapper.map(dto, Persona.class);
    }

}
