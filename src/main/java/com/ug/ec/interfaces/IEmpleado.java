package com.ug.ec.interfaces;

import com.ug.ec.domain.Empleado;
import com.ug.ec.dto.empleado.EmpleadoCreateDto;
import com.ug.ec.dto.empleado.EmpleadoDto;
import com.ug.ec.dto.empleado.EmpleadoSearchDto;
import com.ug.ec.dto.empleado.EmpleadoUpdateDto;

import java.util.List;

public interface IEmpleado {
    List<EmpleadoDto> getAll();
    EmpleadoSearchDto getById(Long id);
    EmpleadoDto create(EmpleadoCreateDto dto);
    EmpleadoDto update(EmpleadoUpdateDto dto);
    void fieldsUpdate(Empleado destino, EmpleadoUpdateDto origen);
    void delete(Long id);
}
