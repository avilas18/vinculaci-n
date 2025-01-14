package com.ug.ec.service;

import com.ug.ec.dao.PersonaDao;
import com.ug.ec.domain.Persona;
import com.ug.ec.dto.PersonaDto;
import com.ug.ec.interfaces.IPersona;
import com.ug.ec.mapper.PersonaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaService implements IPersona {
    @Autowired
    private PersonaDao personaDao;

    @Autowired
    private PersonaMapper personaMapper;

    @Override
    public List<PersonaDto> getAll() {
        List<Persona> personas = personaDao.findAll();

        if(personas.isEmpty()) return null;

        return personaMapper.toPersonasDtos(personas);
    }

    @Override
    public PersonaDto getById(Long id) {
        Persona persona = personaDao.findById(id)
                .orElse(null);

        if(persona == null) return null;

        return personaMapper.toPersonaDto(persona);
    }

    @Override
    public PersonaDto create(PersonaDto personaDto) {
        Persona persona = personaMapper.toPersona(personaDto);
        Persona newPersona = personaDao.save(persona);
        return personaMapper.toPersonaDto(newPersona);
    }

    @Override
    public PersonaDto update(PersonaDto personaDto) {
        boolean isPresent = personaDao.findById(personaDto.getId()).isPresent();

        if(!isPresent) return null;

        Persona persona = personaMapper.toPersona(personaDto);
        Persona personaUpdate = personaDao.save(persona);

        return personaMapper.toPersonaDto(personaUpdate);
    }

    @Override
    public void delete(Long id) {
        Persona persona = personaDao.findById(id).orElse(null);

        if (persona == null) return;

        personaDao.delete(persona);
    }
}
