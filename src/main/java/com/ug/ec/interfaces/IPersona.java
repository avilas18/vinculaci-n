package com.ug.ec.interfaces;

import com.ug.ec.domain.Persona;
import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.persona.PersonaSearchDto;
import com.ug.ec.exception.CustomException;

import java.util.List;

public interface IPersona {
    List<PersonaDto> getAll();
    PersonaSearchDto getById(Long id);
    PersonaDto create(PersonaDto dto) throws CustomException;
    PersonaDto update(PersonaDto dto) throws CustomException;
    void fieldsUpdate(Persona destino, PersonaDto origen) throws CustomException;
    void delete(Long id);
}
