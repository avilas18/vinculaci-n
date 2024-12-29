package com.ug.ec.interfaces;

import com.ug.ec.dto.EmpleadoDto;

import java.util.List;

public interface IEmpleado {
    List<EmpleadoDto> getAll();
    EmpleadoDto getById(Long id);
    EmpleadoDto create(EmpleadoDto empleadoDto);
    EmpleadoDto update(EmpleadoDto empleadoDto);
    void delete(Long id);
}
