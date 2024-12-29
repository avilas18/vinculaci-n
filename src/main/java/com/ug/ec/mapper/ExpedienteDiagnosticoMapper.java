package com.ug.ec.mapper;

import com.ug.ec.domain.ExpedienteDiagnostico;
import com.ug.ec.dto.ExpedienteDiagnosticoDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ExpedienteDiagnosticoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public ExpedienteDiagnosticoDto toExpedienteDiagnosticoDto(ExpedienteDiagnostico expedienteDiagnostico) {
        return mapper.map(expedienteDiagnostico, ExpedienteDiagnosticoDto.class);
    }

    public ExpedienteDiagnostico toExpedienteDiagnostico(ExpedienteDiagnosticoDto expedienteDiagnosticoDto) {
        return mapper.map(expedienteDiagnosticoDto, ExpedienteDiagnostico.class);
    }

    public List<ExpedienteDiagnosticoDto> toExpedienteDiagnosticoDtos(List<ExpedienteDiagnostico> expedientes) {
        return expedientes.stream()
                .map(this::toExpedienteDiagnosticoDto)
                .collect(Collectors.toList());
    }
}
