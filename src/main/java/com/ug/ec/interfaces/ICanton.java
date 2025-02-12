package com.ug.ec.interfaces;

import com.ug.ec.domain.Canton;
import com.ug.ec.dto.canton.CantonCreateDto;
import com.ug.ec.dto.canton.CantonDto;
import com.ug.ec.dto.canton.CantonUpdateDto;

import java.util.List;

public interface ICanton {
    List<CantonDto> getAll();
    CantonDto getById(Long id);
    CantonDto create(CantonCreateDto dto);
    CantonDto update(CantonUpdateDto dto);
    void fieldsUpdate(Canton destino, CantonUpdateDto origen);
    void delete(Long id);
}
