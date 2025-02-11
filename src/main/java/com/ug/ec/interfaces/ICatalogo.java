package com.ug.ec.interfaces;

import com.ug.ec.domain.Catalogo;
import com.ug.ec.dto.catalogo.CatalogoDto;

import java.util.List;

public interface ICatalogo {
    List<CatalogoDto> getAll();
    CatalogoDto getById(Long id);
    CatalogoDto create(CatalogoDto dto);
    CatalogoDto update(CatalogoDto dto);
    void fieldsUpdate(Catalogo destino, CatalogoDto origen);
    void delete(Long id);
}
