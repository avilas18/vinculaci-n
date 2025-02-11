package com.ug.ec.interfaces;

import com.ug.ec.dto.rol.RolDto;

import java.util.List;

public interface IRol {
    List<RolDto> getAll();
    RolDto getById(Long id);
    RolDto create(RolDto rolDto);
    RolDto update(RolDto rolDto);
    void delete(Long id);
}
