package com.ug.ec.mapper;

import com.ug.ec.domain.DetalleReceta;
import com.ug.ec.domain.Empleado;

import com.ug.ec.domain.Medicamento;
import com.ug.ec.dto.detalle_receta.DetalleRecetaCreateDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaSearchDto;
import com.ug.ec.dto.empleado.EmpleadoCreateDto;
import com.ug.ec.dto.empleado.EmpleadoDto;

import com.ug.ec.dto.empleado.EmpleadoSearchDto;
import com.ug.ec.dto.empleado.EmpleadoUpdateDto;
import com.ug.ec.dto.medicamento.MedicamentoNameDto;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class EmpleadoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public EmpleadoMapper() {
        customEmpleadoSearchDto();
        customEmpleadoCreate();
    }

    private void customEmpleadoSearchDto() {
        mapper.addMappings(new PropertyMap<Empleado, EmpleadoSearchDto>() {
            @Override
            protected void configure() {
                map(source.getPersona().getPrimerNombre(), destination.getPersona().getPrimerNombre());
                map(source.getPersona().getPrimerApellido(), destination.getPersona().getPrimerApellido());
                map(source.getPersona().getSegundoApellido(), destination.getPersona().getSegundoApellido());

                map(source.getUsuario().getUsername(), destination.getUsuario().getUsername());

            }
        });

    }

    private void customEmpleadoCreate() {
        mapper.addMappings(new PropertyMap<EmpleadoCreateDto, Empleado>() {
            @Override
            protected void configure() {
                map(source.getPersona(), destination.getPersona().getId());
                map(source.getUsuario(), destination.getUsuario().getId());

            }
        });
    }

    public List<EmpleadoDto> toDtos(List<Empleado> empleados) {
        return empleados.stream()
                .map(empleado -> mapper.map(empleado, EmpleadoDto.class))
                .collect(Collectors.toList());
    }

    public EmpleadoDto toDto(Empleado empleado) {
        return mapper.map(empleado, EmpleadoDto.class);
    }

    public EmpleadoSearchDto toSearchDto(Empleado empleado) {
        return mapper.map(empleado, EmpleadoSearchDto.class);
    }

    public Empleado toEntity(EmpleadoDto dto) {
        return mapper.map(dto, Empleado.class);
    }

    public Empleado toEntity(EmpleadoCreateDto dto) {
        return mapper.map(dto, Empleado.class);
    }

    public Empleado toEntity(EmpleadoUpdateDto dto) {
        return mapper.map(dto, Empleado.class);
    }


}
