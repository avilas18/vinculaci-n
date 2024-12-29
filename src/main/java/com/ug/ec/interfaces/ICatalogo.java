package com.ug.ec.interfaces;

import com.ug.ec.dto.CatalogoDto;

import java.util.List;

public interface ICatalogo {
    List<CatalogoDto> getAll();
    CatalogoDto getById(Long id);
    CatalogoDto create(CatalogoDto catalogoDto);
    CatalogoDto update(Long id, CatalogoDto catalogoDto);
    void delete(Long id);
}
