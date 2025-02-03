package com.ug.ec.interfaces;

import com.ug.ec.dto.EstablecimientoDto;

import java.util.List;

public interface IEstablecimiento {
    List<EstablecimientoDto> getAll();
    EstablecimientoDto getById(long id);
    EstablecimientoDto create(EstablecimientoDto establecimientoDto);
    EstablecimientoDto update(Long id, EstablecimientoDto establecimientoDto);
    void delete(Long id);

}

