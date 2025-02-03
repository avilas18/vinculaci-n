package com.ug.ec.mapper;

import com.ug.ec.domain.Empleado;
import com.ug.ec.dto.EmpleadoDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmpleadoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<EmpleadoDto> toEmpleadosDtos(List<Empleado> empleados) {
        return empleados.stream()
                .map(empleado -> mapper.map(empleado, EmpleadoDto.class))
                .collect(Collectors.toList());
    }

    public Empleado toEmpleado(EmpleadoDto empleadoDto) {
        return mapper.map(empleadoDto, Empleado.class);
    }

    public EmpleadoDto toEmpleadoDto(Empleado empleado) {
        return mapper.map(empleado, EmpleadoDto.class);
    }
}
