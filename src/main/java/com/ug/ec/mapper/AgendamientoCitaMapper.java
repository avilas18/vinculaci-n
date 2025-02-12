package com.ug.ec.mapper;

import com.ug.ec.domain.AgendamientoCita;
import com.ug.ec.domain.Medico;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaCreateDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaSearchDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaUpdateDto;
import com.ug.ec.dto.medico.MedicoNameDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AgendamientoCitaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public AgendamientoCitaMapper() {
        this.customAgendamientoCitaCreate();
        this.customAgendamientoCitaSearchDto();
    }

    private void customAgendamientoCitaSearchDto() {
        mapper.addMappings(new PropertyMap<AgendamientoCita, AgendamientoCitaSearchDto>() {
            @Override
            protected void configure() {
                map(source.getCitaMedica().getMotivoConsulta(), destination.getMotivoConsulta());
                map(source.getMedico().getPersona().getPrimerNombre(), destination.getMedico().getNombre());
                map(source.getMedico().getPersona().getPrimerApellido(), destination.getMedico().getPrimerApellido());
                map(source.getMedico().getPersona().getSegundoApellido(), destination.getMedico().getSegundoApellido());
                map(source.getPaciente().getPersona().getPrimerNombre(), destination.getPaciente().getNombre());
                map(source.getPaciente().getPersona().getPrimerApellido(), destination.getPaciente().getPrimerApellido());
                map(source.getPaciente().getPersona().getSegundoApellido(), destination.getPaciente().getSegundoApellido());
            }
        });
    }

    private void customAgendamientoCitaCreate() {
        mapper.addMappings(new PropertyMap<AgendamientoCitaCreateDto, AgendamientoCita>() {
            @Override
            protected void configure() {
                map(source.getCitaMedica(), destination.getCitaMedica().getId());
                map(source.getMedico(), destination.getMedico().getId());
                map(source.getPaciente(), destination.getPaciente().getId());
            }
        });
    }

    // METODOS DE MAPEO DE ENTIDAD A DTO
    public List<AgendamientoCitaDto> toDtos(List<AgendamientoCita> agendamientoCitas) {
        return agendamientoCitas.stream()
                .map(cita -> mapper.map(cita, AgendamientoCitaDto.class))
                .collect(Collectors.toList());
    }

    public AgendamientoCitaDto toDto(AgendamientoCita agendamientoCita) {
        return mapper.map(agendamientoCita, AgendamientoCitaDto.class);
    }

    public AgendamientoCitaSearchDto toSearchDto(AgendamientoCita agendamientoCita) {
        return mapper.map(agendamientoCita, AgendamientoCitaSearchDto.class);
    }

    /* ########## */

    // METODOS DE MAPEO DE DTO A ENTIDAD

    public AgendamientoCita toEntity(AgendamientoCitaDto dto) {
        return mapper.map(dto, AgendamientoCita.class);
    }

    public AgendamientoCita toEntity(AgendamientoCitaCreateDto dto) {
        return mapper.map(dto, AgendamientoCita.class);
    }
}
