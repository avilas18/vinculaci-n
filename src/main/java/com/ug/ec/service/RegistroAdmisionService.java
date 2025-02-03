package com.ug.ec.service;

import com.ug.ec.dao.RegistroAdmisionDao;
import com.ug.ec.domain.RegistroAdmision;
import com.ug.ec.dto.RegistroAdmisionDto;
import com.ug.ec.interfaces.IRegistroAdmision;
import com.ug.ec.mapper.RegistroAdmisionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistroAdmisionService implements IRegistroAdmision {
    @Autowired
    private RegistroAdmisionDao registroAdmisionDao;

    @Autowired
    private RegistroAdmisionMapper registroAdmisionMapper;

    @Override
    public List<RegistroAdmisionDto> getAll() {
        List<RegistroAdmision> registros = registroAdmisionDao.findAll();
        return registroAdmisionMapper.toRegistroAdmisionDtos(registros);
    }

    @Override
    public RegistroAdmisionDto getById(Long id) {
        RegistroAdmision registro = registroAdmisionDao.findById(id).orElse(null);
        return (registro != null) ? registroAdmisionMapper.toRegistroAdmisionDto(registro) : null;
    }

    @Override
    public RegistroAdmisionDto create(RegistroAdmisionDto registroAdmisionDto) {
        RegistroAdmision registro = registroAdmisionMapper.toRegistroAdmision(registroAdmisionDto);
        RegistroAdmision savedRegistro = registroAdmisionDao.save(registro);
        return registroAdmisionMapper.toRegistroAdmisionDto(savedRegistro);
    }

    @Override
    public RegistroAdmisionDto update(Long id, RegistroAdmisionDto registroAdmisionDto) {
        RegistroAdmision registroExistente = registroAdmisionDao.findById(id).orElse(null);
        if (registroExistente != null) {
            registroExistente.setFechaAdmision(registroAdmisionDto.getFechaAdmision());
            registroExistente.setObservacion(registroAdmisionDto.getObservacion());

            RegistroAdmision updatedRegistro = registroAdmisionDao.save(registroExistente);
            return registroAdmisionMapper.toRegistroAdmisionDto(updatedRegistro);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        registroAdmisionDao.deleteById(id);
    }
}
