package com.ug.ec.interfaces;

import com.ug.ec.dto.BarrioDto;

import java.util.List;

public interface IBarrio {
    List<BarrioDto> getAll();
    BarrioDto getById(Long id);
    BarrioDto create(BarrioDto barrioDto);
    BarrioDto update(Long id, BarrioDto barrioDto);
    void delete(Long id);
}
