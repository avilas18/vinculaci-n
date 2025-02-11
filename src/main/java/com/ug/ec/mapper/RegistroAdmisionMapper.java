package com.ug.ec.mapper;

import com.ug.ec.domain.Receta;
import com.ug.ec.domain.RegistroAdmision;
import com.ug.ec.dto.receta.RecetaCreateDto;
import com.ug.ec.dto.receta.RecetaSearchDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionCreateDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionSearchDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RegistroAdmisionMapper {
    private final ModelMapper mapper = new ModelMapper();

    public RegistroAdmisionMapper() {
        this.customRegistroAdmisionCreate();
        this.customRegistroAdmisionSearchDto();
    }

    private void customRegistroAdmisionSearchDto() {
        mapper.addMappings(new PropertyMap<RegistroAdmision, RegistroAdmisionSearchDto>() {
            @Override
            protected void configure() {
                map(source.getUsuario().getUsername(), destination.getUsuario().getUsername());

                map(source.getEstablecimiento().getEstablecimientoSalud(), destination.getEstablecimiento().getEstablecimientoSalud());
                map(source.getEstablecimiento().getInstitucionSistema(), destination.getEstablecimiento().getInstitucionSistema());

            }
        });

    }

    private void customRegistroAdmisionCreate() {
        mapper.addMappings(new PropertyMap<RegistroAdmisionCreateDto, RegistroAdmision>() {
            @Override
            protected void configure() {
                map(source.getUsuario(), destination.getUsuario().getId());
                map(source.getEstablecimiento(), destination.getEstablecimiento().getId());
            }
        });
    }

    public List<RegistroAdmisionDto> toDtos(List<RegistroAdmision> registros) {
        return registros.stream()
                .map(registro -> mapper.map(registro, RegistroAdmisionDto.class))
                .collect(Collectors.toList());
    }

    public RegistroAdmisionDto toDto(RegistroAdmision registro) {
        return mapper.map(registro, RegistroAdmisionDto.class);
    }

    public RegistroAdmisionSearchDto toSearchDto(RegistroAdmision registro) {
        return mapper.map(registro, RegistroAdmisionSearchDto.class);
    }

    public RegistroAdmision toEntity(RegistroAdmisionDto dto) {
        return mapper.map(dto, RegistroAdmision.class);
    }

    public RegistroAdmision toEntity(RegistroAdmisionCreateDto dto) {
        return mapper.map(dto, RegistroAdmision.class);
    }

}
