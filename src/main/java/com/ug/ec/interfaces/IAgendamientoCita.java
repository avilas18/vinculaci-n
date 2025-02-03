package com.ug.ec.interfaces;

import com.ug.ec.dto.AgendamientoCitaDto;

import java.util.List;

public interface IAgendamientoCita {
    List<AgendamientoCitaDto> getAll();
    AgendamientoCitaDto getById(Long id);
    AgendamientoCitaDto create(AgendamientoCitaDto agendamientoCitaDto);
    AgendamientoCitaDto update(Long id, AgendamientoCitaDto agendamientoCitaDto);
    void delete(Long id);
}
