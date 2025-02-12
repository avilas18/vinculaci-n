package com.ug.ec.interfaces;

import com.ug.ec.domain.Permiso;
import com.ug.ec.dto.permiso.PermisoDto;
import com.ug.ec.dto.permiso.PermisoNameDto;

import java.util.List;

public interface IPermiso {
    List<PermisoDto> getAll();
    PermisoNameDto getById(Long id);
    PermisoDto create(PermisoDto dto);
    PermisoDto update(PermisoDto dto);
    void fieldsUpdate(Permiso destino, PermisoDto origen);
    void delete(Long id);
}
