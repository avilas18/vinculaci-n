package com.ug.ec.interfaces;

import com.ug.ec.dto.RolDto;

import java.util.List;

public interface IRol {
    List<RolDto> getAll();
    RolDto getById(Long id);
    RolDto create(RolDto rolDto);
    RolDto update(Long id, RolDto rolDto);
    void delete(Long id);
}
