package com.ug.ec.interfaces;

import com.ug.ec.dto.CitaMedicaDto;

import java.util.List;

public interface ICitaMedica {
    List<CitaMedicaDto> getAll();
    CitaMedicaDto getById(Long id);
    CitaMedicaDto create(CitaMedicaDto citaMedicaDto);
    CitaMedicaDto update(Long id, CitaMedicaDto citaMedicaDto);
    void delete(Long id);
}
