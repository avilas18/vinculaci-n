package com.ug.ec.mapper;

import com.ug.ec.domain.Expediente;
import com.ug.ec.dto.ExpedienteDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ExpedienteMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<ExpedienteDto> toExpedienteDtos(List<Expediente> expedientes) {
        return expedientes.stream()
                .map(expediente -> mapper.map(expediente, ExpedienteDto.class))
                .collect(Collectors.toList());
    }

    public Expediente toExpediente(ExpedienteDto expedienteDto) {
        return mapper.map(expedienteDto, Expediente.class);
    }
}
