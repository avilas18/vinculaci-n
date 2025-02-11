package com.ug.ec.interfaces;

import com.ug.ec.domain.CitaMedica;
import com.ug.ec.dto.cita_medica.CitaMedicaDto;

import java.util.List;

public interface ICitaMedica {
    List<CitaMedicaDto> getAll();
    CitaMedicaDto getById(Long id);
    CitaMedicaDto create(CitaMedicaDto citaMedicaDto);
    CitaMedicaDto update(CitaMedicaDto citaMedicaDto);
    void fieldsUpdate(CitaMedica destino, CitaMedicaDto origen);
    void delete(Long id);
}
