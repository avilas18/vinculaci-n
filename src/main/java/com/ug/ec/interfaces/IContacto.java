package com.ug.ec.interfaces;

import com.ug.ec.domain.Contacto;
import com.ug.ec.dto.contacto.ContactoCreateDto;
import com.ug.ec.dto.contacto.ContactoDto;
import com.ug.ec.dto.contacto.ContactoSearchDto;
import com.ug.ec.dto.contacto.ContactoUpdateDto;

import java.util.List;

public interface IContacto {
    List<ContactoDto> getAll();
    ContactoSearchDto getById(Long id);
    ContactoDto create(ContactoCreateDto dto);
    ContactoDto update(ContactoUpdateDto dto);
    void fieldsUpdate(Contacto destino, ContactoUpdateDto origen);
    void delete(Long id);
}
