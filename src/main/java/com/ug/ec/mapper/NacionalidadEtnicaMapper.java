package com.ug.ec.mapper;

import com.ug.ec.domain.Medico;
import com.ug.ec.domain.NacionalidadEtnica;
import com.ug.ec.dto.medico.MedicoCreateDto;
import com.ug.ec.dto.medico.MedicoSearchDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaCreateDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaSearchDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class NacionalidadEtnicaMapper {

    private final ModelMapper mapper = new ModelMapper();

    public NacionalidadEtnicaMapper() {
        this.customNacionalidadCreate();
        this.customNacionalidadEtnicaSearchDto();
    }

    private void customNacionalidadEtnicaSearchDto() {
        mapper.addMappings(new PropertyMap<NacionalidadEtnica, NacionalidadEtnicaSearchDto>() {
            @Override
            protected void configure() {
                map(source.getPueblo().getNombrePueblo(), destination.getPueblo());
            }
        });

    }

    private void customNacionalidadCreate() {
        mapper.addMappings(new PropertyMap<NacionalidadEtnicaCreateDto, NacionalidadEtnica>() {
            @Override
            protected void configure() {
                map(source.getPueblo(), destination.getPueblo().getId());
            }
        });
    }

    public List<NacionalidadEtnicaDto> toDtos(List<NacionalidadEtnica> nacionalidadesEtnicas) {
        return nacionalidadesEtnicas.stream()
                .map(nacionalidadEtnica -> mapper.map(nacionalidadEtnica, NacionalidadEtnicaDto.class))
                .collect(Collectors.toList());
    }

    public NacionalidadEtnicaDto toDto(NacionalidadEtnica nacionalidadEtnica) {
        return mapper.map(nacionalidadEtnica, NacionalidadEtnicaDto.class);
    }
    public NacionalidadEtnicaSearchDto toSearchDto(NacionalidadEtnica nacionalidadEtnica) {
        return mapper.map(nacionalidadEtnica, NacionalidadEtnicaSearchDto.class);
    }

    public NacionalidadEtnica toEntity(NacionalidadEtnicaDto dto) {
        return mapper.map(dto, NacionalidadEtnica.class);
    }
    public NacionalidadEtnica toEntity(NacionalidadEtnicaCreateDto dto) {
        return mapper.map(dto, NacionalidadEtnica.class);
    }
    public NacionalidadEtnica toEntity(NacionalidadEtnicaUpdateDto dto) {
        return mapper.map(dto, NacionalidadEtnica.class);
    }
}
