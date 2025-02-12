package com.ug.ec.mapper;

import com.ug.ec.domain.NacionalidadEtnica;
import com.ug.ec.domain.Parroquia;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaCreateDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaSearchDto;
import com.ug.ec.dto.parroquia.ParroquiaCreateDto;
import com.ug.ec.dto.parroquia.ParroquiaDto;
import com.ug.ec.dto.parroquia.ParroquiaSearchDto;
import com.ug.ec.dto.parroquia.ParroquiaUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ParroquiaMapper {

    private final ModelMapper mapper = new ModelMapper();

    public ParroquiaMapper() {
        this.customParroquiaCreate();
        this.customParroquiaSearchDto();
    }

    private void customParroquiaSearchDto() {
        mapper.addMappings(new PropertyMap<Parroquia, ParroquiaSearchDto>() {
            @Override
            protected void configure() {
                map(source.getCanton().getNombreCanton(), destination.getCanton().getNombreCanton());
            }
        });

    }

    private void customParroquiaCreate() {
        mapper.addMappings(new PropertyMap<ParroquiaCreateDto, Parroquia>() {
            @Override
            protected void configure() {
                map(source.getCanton(), destination.getCanton().getId());
            }
        });
    }

    public List<ParroquiaDto> toDtos(List<Parroquia> parroquias) {
        return parroquias.stream()
                .map(parroquia -> mapper.map(parroquia, ParroquiaDto.class))
                .collect(Collectors.toList());
    }

    public ParroquiaDto toDto(Parroquia parroquia) {
        return mapper.map(parroquia, ParroquiaDto.class);
    }
    public ParroquiaSearchDto toSearchDto(Parroquia parroquia) {
        return mapper.map(parroquia, ParroquiaSearchDto.class);
    }

    public Parroquia toEntity(ParroquiaDto parroquiaDto) {
        return mapper.map(parroquiaDto, Parroquia.class);
    }

    public Parroquia toEntity(ParroquiaCreateDto dto) {
        return mapper.map(dto, Parroquia.class);
    }

    public Parroquia toEntity(ParroquiaUpdateDto dto) {
        return mapper.map(dto, Parroquia.class);
    }
}
