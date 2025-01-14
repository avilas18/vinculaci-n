package com.ug.ec.interfaces;

import com.ug.ec.dto.PermisoDto;

import java.util.List;

public interface IPermiso {
    List<PermisoDto> getAll();
    PermisoDto getById(Long id);
    PermisoDto create(PermisoDto permisoDto);
    PermisoDto update(PermisoDto permisoDto);
    void delete(Long id);
}
