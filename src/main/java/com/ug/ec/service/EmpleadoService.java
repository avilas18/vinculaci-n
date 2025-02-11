package com.ug.ec.service;

import com.ug.ec.dao.EmpleadoDao;
import com.ug.ec.dao.PersonaDao;
import com.ug.ec.dao.UsuarioDao;
import com.ug.ec.domain.Empleado;
import com.ug.ec.domain.Persona;
import com.ug.ec.domain.Usuario;
import com.ug.ec.dto.empleado.EmpleadoCreateDto;
import com.ug.ec.dto.empleado.EmpleadoDto;
import com.ug.ec.dto.empleado.EmpleadoSearchDto;
import com.ug.ec.dto.empleado.EmpleadoUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IEmpleado;
import com.ug.ec.mapper.EmpleadoMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService implements IEmpleado {
    @Autowired
    private EmpleadoDao empleadoDao;

    @Autowired
    private PersonaDao personaDao;

    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private EmpleadoMapper empleadoMapper;

    @Override
    public List<EmpleadoDto> getAll() {
        try {
            List<Empleado> empleados = empleadoDao.findAll();

            return empleadoMapper.toDtos(empleados);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public EmpleadoSearchDto getById(Long id) {
        Empleado empleado = empleadoDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return empleadoMapper.toSearchDto(empleado);
    }

    @Override
    @Transactional
    public EmpleadoDto create(EmpleadoCreateDto dto) {
        Persona persona = personaDao.findById(dto.getPersona())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "La persona ingresada no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Usuario usuario = usuarioDao.findById(dto.getUsuario())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "El usuario ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Empleado empleado = empleadoMapper.toEntity(dto);
        empleado.setPersona(persona);
        empleado.setUsuario(usuario);

        Empleado newEmpleado = empleadoDao.save(empleado);
        return empleadoMapper.toDto(newEmpleado);
    }

    @Override
    @Transactional
    public EmpleadoDto update(EmpleadoUpdateDto dto) {
        Empleado empleadoSearch = empleadoDao.findById(dto.getId())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Empleado beforeUpdate = new Empleado();
        BeanUtils.copyProperties(empleadoSearch, beforeUpdate);

        fieldsUpdate(empleadoSearch, dto);

        if(!empleadoSearch.equals(beforeUpdate)) {
            Empleado empleadoUpdate = empleadoDao.save(empleadoSearch);
            return empleadoMapper.toDto(empleadoUpdate);
        }

        return empleadoMapper.toDto(empleadoSearch);
    }

    @Override
    public void fieldsUpdate(Empleado destino, EmpleadoUpdateDto origen) {
        Optional.ofNullable(origen.getPersona()).ifPresent(id -> {
            destino.setPersona(
                    personaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                    "La persona ingresada no existe",
                                    HttpStatus.NOT_FOUND,
                                    "404"
                            )
                    )
            );
        });
        Optional.ofNullable(origen.getUsuario()).ifPresent(id -> {
            destino.setUsuario(
                    usuarioDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                    "El usuario ingresado no existe",
                                    HttpStatus.NOT_FOUND,
                                    "404"
                            )
                    )
            );
        });
    }

    @Override
    public void delete(Long id) {
        Empleado empleado = empleadoDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        empleadoDao.delete(empleado);
    }
}
