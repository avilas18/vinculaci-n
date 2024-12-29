package com.ug.ec.interfaces;

import com.ug.ec.dto.RecetaDto;

import java.util.List;

public interface IReceta {
    List<RecetaDto> getAll();
    RecetaDto getById(Long id);
    RecetaDto create(RecetaDto recetaDto);
    RecetaDto update(Long id, RecetaDto recetaDto);
    void delete(Long id);
};