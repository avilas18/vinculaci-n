package com.ug.ec.mapper;

import com.ug.ec.domain.ExpedienteDiagnostico;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoSearchDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoCreateDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ExpedienteDiagnosticoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public ExpedienteDiagnosticoMapper() {
        this.customExpedienteDiagnosticoCreate();
        this.customExpedienteDiagnosticoSearchDto();
    }

    private void customExpedienteDiagnosticoSearchDto() {
        mapper.addMappings(new PropertyMap<ExpedienteDiagnostico, ExpedienteDiagnosticoSearchDto>() {
            @Override
            protected void configure() {
                map(source.getExpediente().getObservaciones(), destination.getObservaciones());
                map(source.getMedico().getPersona().getPrimerNombre(), destination.getMedico().getNombre());
                map(source.getMedico().getPersona().getPrimerApellido(), destination.getMedico().getPrimerApellido());
                map(source.getMedico().getPersona().getSegundoApellido(), destination.getMedico().getSegundoApellido());
            }
        });

    }

    private void customExpedienteDiagnosticoCreate() {
        mapper.addMappings(new PropertyMap<ExpedienteDiagnosticoCreateDto, ExpedienteDiagnostico>() {
            @Override
            protected void configure() {
                map(source.getMedico(), destination.getMedico().getId());
                map(source.getExpediente(), destination.getExpediente().getId());
            }
        });
    }

    public ExpedienteDiagnosticoDto toDto(ExpedienteDiagnostico expedienteDiagnostico) {
        return mapper.map(expedienteDiagnostico, ExpedienteDiagnosticoDto.class);
    }

    public ExpedienteDiagnosticoSearchDto toSearchDto(ExpedienteDiagnostico expedienteDiagnostico) {
        return mapper.map(expedienteDiagnostico, ExpedienteDiagnosticoSearchDto.class);
    }

    public List<ExpedienteDiagnosticoDto> toDtos(List<ExpedienteDiagnostico> expedientes) {
        return expedientes.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ExpedienteDiagnostico toEntity(ExpedienteDiagnosticoDto dto) {
        return mapper.map(dto, ExpedienteDiagnostico.class);
    }

    public ExpedienteDiagnostico toEntity(ExpedienteDiagnosticoCreateDto dto) {
        return mapper.map(dto, ExpedienteDiagnostico.class);
    }

    public ExpedienteDiagnostico toEntity(ExpedienteDiagnosticoUpdateDto dto) {
        return mapper.map(dto, ExpedienteDiagnostico.class);
    }
}
