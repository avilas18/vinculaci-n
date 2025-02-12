package com.ug.ec.interfaces;

import com.ug.ec.domain.Barrio;
import com.ug.ec.dto.barrio.BarrioCreateDto;
import com.ug.ec.dto.barrio.BarrioDto;
import com.ug.ec.dto.barrio.BarrioUpdateDto;

import java.util.List;

public interface IBarrio {
    List<BarrioDto> getAll();
    BarrioDto getById(Long id);
    BarrioDto create(BarrioCreateDto dto);
    BarrioDto update(BarrioUpdateDto dto);
    void fieldsUpdate(Barrio destino, BarrioUpdateDto origen);
    void delete(Long id);
}
