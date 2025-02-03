package com.ug.ec.interfaces;

import com.ug.ec.dto.RegistroCambioDto;

import java.util.List;

public interface IRegistroCambio {
    List<RegistroCambioDto> getAll();
    RegistroCambioDto getById(Long id);
    RegistroCambioDto create(RegistroCambioDto registroCambioDto);
    RegistroCambioDto update(Long id, RegistroCambioDto registroCambioDto);
    void delete(Long id);
}
