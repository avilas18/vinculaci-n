package com.ug.ec.interfaces;

import com.ug.ec.dto.ProvinciaDto;

import java.util.List;

public interface IProvincia {
    List<ProvinciaDto> getAll();
    ProvinciaDto getById(Long id);
    ProvinciaDto create(ProvinciaDto provinciaDto);
    ProvinciaDto update(Long id, ProvinciaDto provinciaDto);
    void delete(Long id);
}
