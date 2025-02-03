package com.ug.ec.interfaces;

import com.ug.ec.dto.ContactoDto;

import java.util.List;

public interface IContacto {
    List<ContactoDto> getAll();
    ContactoDto getById(Long id);
    ContactoDto create(ContactoDto contactoDto);
    ContactoDto update(Long id, ContactoDto contactoDto);
    void delete(Long id);
}
