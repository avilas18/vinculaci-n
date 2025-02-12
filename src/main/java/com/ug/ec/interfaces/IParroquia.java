package com.ug.ec.interfaces;

import com.ug.ec.domain.Parroquia;
import com.ug.ec.dto.parroquia.ParroquiaCreateDto;
import com.ug.ec.dto.parroquia.ParroquiaDto;
import com.ug.ec.dto.parroquia.ParroquiaSearchDto;
import com.ug.ec.dto.parroquia.ParroquiaUpdateDto;

import java.util.List;

public interface IParroquia {
    List<ParroquiaDto> getAll();
    ParroquiaSearchDto getById(Long id);
    ParroquiaDto create(ParroquiaCreateDto dto);
    ParroquiaDto update(ParroquiaUpdateDto dto);
    void fieldsUpdate(Parroquia destino, ParroquiaUpdateDto origen);
    void delete(Long id);
}
