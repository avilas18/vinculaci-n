package com.ug.ec.interfaces;

import java.util.List;

import com.ug.ec.domain.Establecimiento;
import com.ug.ec.dto.establecimiento.EstablecimientoDto;

public interface IEstablecimiento {
    List<EstablecimientoDto> getAll();
    EstablecimientoDto getById(long id);
    EstablecimientoDto create(EstablecimientoDto dto);
    EstablecimientoDto update(EstablecimientoDto dto);
    void fieldsUpdate(Establecimiento destino, EstablecimientoDto origen);
    void delete(Long id);

}

