package com.ug.ec.interfaces;

import com.ug.ec.dto.ParroquiaDto;

import java.util.List;

public interface IParroquia {
    List<ParroquiaDto> getAll();
    ParroquiaDto getById(Long id);
    ParroquiaDto create(ParroquiaDto parroquiaDto);
    ParroquiaDto update(Long id, ParroquiaDto parroquiaDto);
    void delete(Long id);
}
