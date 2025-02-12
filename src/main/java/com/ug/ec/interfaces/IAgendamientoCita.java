package com.ug.ec.interfaces;

import com.ug.ec.domain.AgendamientoCita;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaCreateDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaSearchDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaUpdateDto;

import java.util.List;

public interface IAgendamientoCita {
    List<AgendamientoCitaDto> getAll();
    AgendamientoCitaSearchDto getById(Long id);
    AgendamientoCitaDto create(AgendamientoCitaCreateDto dto);
    AgendamientoCitaDto update(AgendamientoCitaUpdateDto dto);
    void fieldsUpdate(AgendamientoCita destino, AgendamientoCitaUpdateDto origen);
    void delete(Long id);
}
