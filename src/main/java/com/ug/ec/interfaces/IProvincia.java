package com.ug.ec.interfaces;

import com.ug.ec.domain.Provincia;
import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.dto.provincia.ProvinciaNameDto;

import java.util.List;

public interface IProvincia {
    List<ProvinciaDto> getAll();
    ProvinciaNameDto getById(Long id);
    ProvinciaDto create(ProvinciaDto dto);
    ProvinciaDto update(ProvinciaDto dto);
    void fieldsUpdate(Provincia destino, ProvinciaDto origen);
    void delete(Long id);
}
