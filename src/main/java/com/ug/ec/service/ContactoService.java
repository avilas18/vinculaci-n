package com.ug.ec.service;

import com.ug.ec.dao.ContactoDao;
import com.ug.ec.dao.PacienteDao;
import com.ug.ec.dao.PersonaDao;
import com.ug.ec.domain.Contacto;
import com.ug.ec.domain.Paciente;
import com.ug.ec.domain.Persona;
import com.ug.ec.dto.contacto.ContactoCreateDto;
import com.ug.ec.dto.contacto.ContactoDto;
import com.ug.ec.dto.contacto.ContactoSearchDto;
import com.ug.ec.dto.contacto.ContactoUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IContacto;
import com.ug.ec.mapper.ContactoMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ContactoService implements IContacto {
    @Autowired
    private ContactoDao contactoDao;

    @Autowired
    private PersonaDao personaDao;

    @Autowired
    private PacienteDao pacienteDao;

    @Autowired
    private ContactoMapper contactoMapper;

    @Override
    public List<ContactoDto> getAll() {
        try {
            List<Contacto> contactos = contactoDao.findAll();

            return contactoMapper.toDtos(contactos);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public ContactoSearchDto getById(Long id) {
        Contacto contacto = contactoDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return contactoMapper.toSearchDto(contacto);
    }

    @Override
    @Transactional
    public ContactoDto create(ContactoCreateDto dto) {
        Persona persona = personaDao.findById(dto.getPersona())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "La persona ingresada no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Paciente paciente = pacienteDao.findById(dto.getPaciente())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "El paciente ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Contacto contacto = contactoMapper.toEntity(dto);
        contacto.setPaciente(paciente);
        contacto.setPersona(persona);

        Contacto newContacto = contactoDao.save(contacto);

        return contactoMapper.toDto(newContacto);
    }

    @Override
    @Transactional
    public ContactoDto update(ContactoUpdateDto dto) {
        Contacto contactoSearch = contactoDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Contacto beforeUpdate = new Contacto();
        BeanUtils.copyProperties(contactoSearch, beforeUpdate);

        fieldsUpdate(contactoSearch, dto);

        if(!contactoSearch.equals(beforeUpdate)) {
            Contacto contactoUpdate = contactoDao.save(contactoSearch);
            return contactoMapper.toDto(contactoUpdate);
        }

        return contactoMapper.toDto(contactoSearch);
    }

    @Override
    public void fieldsUpdate(Contacto destino, ContactoUpdateDto origen) {
        Optional.ofNullable(origen.getParentezco()).ifPresent(destino::setParentezco);
        Optional.ofNullable(origen.getPersona()).ifPresent(id -> {
            destino.setPersona(
                    personaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "La persona ingresada no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                            )
                    )
            );
        });
        Optional.ofNullable(origen.getPaciente()).ifPresent(id -> {
            destino.setPaciente(
                    pacienteDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El paciente ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                            )
                    )
            );
        });
    }

    @Override
    public void delete(Long id) {
        Contacto contacto = contactoDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        contactoDao.delete(contacto);
    }
}
