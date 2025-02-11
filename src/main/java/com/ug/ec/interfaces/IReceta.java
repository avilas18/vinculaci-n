package com.ug.ec.interfaces;

import com.ug.ec.domain.Receta;
import com.ug.ec.dto.receta.RecetaCreateDto;
import com.ug.ec.dto.receta.RecetaDto;
import com.ug.ec.dto.receta.RecetaSearchDto;
import com.ug.ec.dto.receta.RecetaUpdateDto;

import java.util.List;

public interface IReceta {
    List<RecetaDto> getAll();
    RecetaSearchDto getById(Long id);
    RecetaDto create(RecetaCreateDto dto);
    RecetaDto update(RecetaUpdateDto dto);
    void fieldsUpdate(Receta destino, RecetaUpdateDto origen);
    void delete(Long id);
};