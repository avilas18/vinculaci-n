package com.ug.ec.interfaces;

import com.ug.ec.dto.RegistroAdmisionDto;

import java.util.List;

public interface IRegistroAdmision {
    List<RegistroAdmisionDto> getAll();
    RegistroAdmisionDto getById(Long id);
    RegistroAdmisionDto create(RegistroAdmisionDto registroAdmisionDto);
    RegistroAdmisionDto update(Long id, RegistroAdmisionDto registroAdmisionDto);
    void delete(Long id);
}
