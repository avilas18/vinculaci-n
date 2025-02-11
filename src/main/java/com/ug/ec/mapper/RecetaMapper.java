package com.ug.ec.mapper;

import com.ug.ec.domain.Medico;
import com.ug.ec.domain.Receta;
import com.ug.ec.dto.medico.MedicoCreateDto;
import com.ug.ec.dto.medico.MedicoNameDto;
import com.ug.ec.dto.medico.MedicoSearchDto;
import com.ug.ec.dto.receta.RecetaCreateDto;
import com.ug.ec.dto.receta.RecetaDto;
import com.ug.ec.dto.receta.RecetaSearchDto;
import com.ug.ec.dto.receta.RecetaUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RecetaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public RecetaMapper() {
        this.customRecetaCreate();
        this.customRecetaSearchDto();
    }

    private void customRecetaSearchDto() {
        mapper.addMappings(new PropertyMap<Receta, RecetaSearchDto>() {
            @Override
            protected void configure() {
                map(source.getPaciente().getPersona().getPrimerNombre(), destination.getPaciente().getNombre());
                map(source.getPaciente().getPersona().getPrimerApellido(), destination.getPaciente().getPrimerApellido());
                map(source.getPaciente().getPersona().getSegundoApellido(), destination.getPaciente().getSegundoApellido());

                map(source.getExpedienteDiagnostico().getPeso(), destination.getExpedienteDiagnostico().getPeso());
                map(source.getExpedienteDiagnostico().getEdad(), destination.getExpedienteDiagnostico().getEdad());
                map(source.getExpedienteDiagnostico().getAltura(), destination.getExpedienteDiagnostico().getAltura());
                map(source.getExpedienteDiagnostico().getPresionArterial(), destination.getExpedienteDiagnostico().getPresionArterial());

            }
        });

    }

    private void customRecetaCreate() {
        mapper.addMappings(new PropertyMap<RecetaCreateDto, Receta>() {
            @Override
            protected void configure() {
                map(source.getExpedienteDiagnostico(), destination.getExpedienteDiagnostico().getId());
                map(source.getPaciente(), destination.getPaciente().getId());
            }
        });
    }

    public List<RecetaDto> toDtos(List<Receta> recetas) {
        return recetas.stream()
                .map(receta -> mapper.map(receta, RecetaDto.class))
                .collect(Collectors.toList());
    }

    public RecetaDto toDto(Receta receta) {
        return mapper.map(receta, RecetaDto.class);
    }
    public RecetaSearchDto toSearchDto(Receta receta) {
        return mapper.map(receta, RecetaSearchDto.class);
    }

    public Receta toEntity(RecetaDto dto) {
        return mapper.map(dto, Receta.class);
    }
    public Receta toEntity(RecetaCreateDto dto) {
        return mapper.map(dto, Receta.class);
    }
    public Receta toEntity(RecetaUpdateDto dto) {
        return mapper.map(dto, Receta.class);
    }

}
