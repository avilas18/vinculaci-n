package com.ug.ec.interfaces;

import com.ug.ec.dto.AutoidentificacionEtnicaDto;

import java.util.List;

public interface IAutoidentificacionEtnica {
    List<AutoidentificacionEtnicaDto> getAll();
    AutoidentificacionEtnicaDto getById(Long id);
    AutoidentificacionEtnicaDto create(AutoidentificacionEtnicaDto autoidentificacionEtnicaDto);
    AutoidentificacionEtnicaDto update(AutoidentificacionEtnicaDto autoidentificacionEtnicaDto);
    void delete(Long id);
}
