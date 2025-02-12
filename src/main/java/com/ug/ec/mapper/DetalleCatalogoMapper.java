package com.ug.ec.mapper;

import com.ug.ec.domain.Contacto;
import com.ug.ec.domain.DetalleCatalogo;
import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.contacto.ContactoCreateDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoCreateDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoSearchDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoUpdateDto;
import com.ug.ec.dto.paciente.PacienteNameDto;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DetalleCatalogoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public DetalleCatalogoMapper() {
        customDetalleCatalogoCreate();
        customDetalleCatalogoSearchDto();
    }

    private void customDetalleCatalogoSearchDto() {
        mapper.addMappings(new PropertyMap<DetalleCatalogo, DetalleCatalogoSearchDto>() {
            @Override
            protected void configure() {
                map(source.getCatalogo().getNombreCatalogo(), destination.getNombreCatalogo());
                using((Converter<Set<Paciente>, Set<PacienteNameDto>>) ctx ->
                        ctx.getSource().stream()
                                .map(paciente -> {
                                    PacienteNameDto pacienteNameDto = new PacienteNameDto();
                                    pacienteNameDto.setNombre(paciente.getPersona().getPrimerNombre());
                                    pacienteNameDto.setPrimerApellido(paciente.getPersona().getPrimerApellido());
                                    pacienteNameDto.setSegundoApellido(paciente.getPersona().getSegundoApellido());
                                    return pacienteNameDto;
                                })
                                .collect(Collectors.toSet()))
                        .map(source.getPacientes(), destination.getPacientes());

            }
        });
    }

    private void customDetalleCatalogoCreate() {
        mapper.addMappings(new PropertyMap<DetalleCatalogoCreateDto, DetalleCatalogo>() {
            @Override
            protected void configure() {
                map(source.getCatalogo(), destination.getCatalogo().getId());
                using((Converter<Set<Long>, Set<Paciente>>) ctx ->
                        ctx.getSource().stream()
                                .map(id -> {
                                    Paciente paciente = new Paciente();
                                    paciente.setId(id); // Solo asignamos el ID
                                    return paciente;
                                })
                                .collect(Collectors.toSet()))
                        .map(source.getPacientes(), destination.getPacientes());
            }
        });
    }

    private void customContactoCreate() {
        mapper.addMappings(new PropertyMap<ContactoCreateDto, Contacto>() {
            @Override
            protected void configure() {
                map(source.getPaciente(), destination.getPaciente().getId());
                map(source.getPersona(), destination.getPersona().getId());
            }
        });
    }

    public List<DetalleCatalogoDto> toDtos(List<DetalleCatalogo> detalleCatalogos) {
        return detalleCatalogos.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
    public DetalleCatalogoDto toDto(DetalleCatalogo detalleCatalogo) {
        return mapper.map(detalleCatalogo, DetalleCatalogoDto.class);
    }
    public DetalleCatalogoSearchDto toSearchDto(DetalleCatalogo detalleCatalogo) {
        return mapper.map(detalleCatalogo, DetalleCatalogoSearchDto.class);
    }

    public DetalleCatalogo toEntity(DetalleCatalogoDto dto) {
        return mapper.map(dto, DetalleCatalogo.class);
    }
    public DetalleCatalogo toEntity(DetalleCatalogoCreateDto dto) {
        return mapper.map(dto, DetalleCatalogo.class);
    }
    public DetalleCatalogo toEntity(DetalleCatalogoUpdateDto dto) {
        return mapper.map(dto, DetalleCatalogo.class);
    }


}
