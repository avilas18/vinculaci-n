package com.ug.ec.service;

import com.ug.ec.dao.ContactoDao;
import com.ug.ec.dto.ContactoDto;
import com.ug.ec.interfaces.IContacto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoService implements IContacto {
    @Autowired
    private ContactoDao contactoDao;

    @Override
    public List<ContactoDto> getAll() {
        return List.of();
    }

    @Override
    public ContactoDto getById(Long id) {
        return null;
    }

    @Override
    public ContactoDto create(ContactoDto contactoDto) {
        return null;
    }

    @Override
    public ContactoDto update(Long id, ContactoDto contactoDto) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
