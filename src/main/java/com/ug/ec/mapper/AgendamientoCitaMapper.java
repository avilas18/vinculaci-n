package com.ug.ec.mapper;

import com.ug.ec.domain.AgendamientoCita;
import com.ug.ec.dto.AgendamientoCitaDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AgendamientoCitaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<AgendamientoCitaDto> toAgendamientoCitasDtos(List<AgendamientoCita> agendamientoCitas) {
        return agendamientoCitas.stream()
                .map(cita -> mapper.map(cita, AgendamientoCitaDto.class))
                .collect(Collectors.toList());
    }

    public AgendamientoCita toAgendamientoCita(AgendamientoCitaDto agendamientoCitaDto) {
        return mapper.map(agendamientoCitaDto, AgendamientoCita.class);
    }

    public AgendamientoCitaDto toAgendamientoCitaDto(AgendamientoCita agendamientoCita) {
        return mapper.map(agendamientoCita, AgendamientoCitaDto.class);
    }
}
