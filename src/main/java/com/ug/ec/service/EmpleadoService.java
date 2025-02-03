package com.ug.ec.service;

import com.ug.ec.dao.EmpleadoDao;
import com.ug.ec.domain.Empleado;
import com.ug.ec.dto.EmpleadoDto;
import com.ug.ec.interfaces.IEmpleado;
import com.ug.ec.mapper.EmpleadoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService implements IEmpleado {
    @Autowired
    private EmpleadoDao empleadoDao;

    @Autowired
    private EmpleadoMapper empleadoMapper;

    @Override
    public List<EmpleadoDto> getAll() {
        List<Empleado> empleados = empleadoDao.findAll();

        if(empleados.isEmpty()) return null;

        return empleadoMapper.toEmpleadosDtos(empleados);
    }

    @Override
    public EmpleadoDto getById(Long id) {
        Empleado empleado = empleadoDao.findById(id)
                .orElse(null);

        if(empleado == null) return null;

        return empleadoMapper.toEmpleadoDto(empleado);
    }

    @Override
    public EmpleadoDto create(EmpleadoDto empleadoDto) {
        Empleado empleado = empleadoMapper.toEmpleado(empleadoDto);
        Empleado newEmpleado = empleadoDao.save(empleado);
        return empleadoMapper.toEmpleadoDto(newEmpleado);
    }

    @Override
    public EmpleadoDto update(EmpleadoDto empleadoDto) {
        boolean isPresent = empleadoDao.findById(empleadoDto.getId()).isPresent();

        if(!isPresent) return null;

        Empleado empleado = empleadoMapper.toEmpleado(empleadoDto);
        Empleado empleadoUpdate = empleadoDao.save(empleado);

        return empleadoMapper.toEmpleadoDto(empleadoUpdate);
    }

    @Override
    public void delete(Long id) {

    }
}
