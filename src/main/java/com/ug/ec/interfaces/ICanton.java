package com.ug.ec.interfaces;

import com.ug.ec.dto.CantonDto;

import java.util.List;

public interface ICanton {
    List<CantonDto> getAll();
    CantonDto getById(Long id);
    CantonDto create(CantonDto cantonDto);
    CantonDto update(CantonDto cantonDto);
    void delete(Long id);
}
