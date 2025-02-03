package com.ug.ec.interfaces;

import com.ug.ec.dto.PersonaDto;

import java.util.List;

public interface IPersona {
    List<PersonaDto> getAll();
    PersonaDto getById(Long id);
    PersonaDto create(PersonaDto personaDto);
    PersonaDto update(PersonaDto personaDto);
    void delete(Long id);
}
