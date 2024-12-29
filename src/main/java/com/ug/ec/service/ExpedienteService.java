package com.ug.ec.service;

import com.ug.ec.dao.ExpedienteDao;
import com.ug.ec.domain.Expediente;
import com.ug.ec.dto.ExpedienteDto;
import com.ug.ec.interfaces.IExpediente;
import com.ug.ec.mapper.ExpedienteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpedienteService implements IExpediente {
    @Autowired
    private ExpedienteDao expedienteDao;

    @Autowired
    private ExpedienteMapper expedienteMapper;

    @Override
    public List<ExpedienteDto> getAll() {
        List<Expediente> expedientes = expedienteDao.findAll();
        return expedienteMapper.toExpedienteDtos(expedientes);
    }

    @Override
    public ExpedienteDto getById(Long id) {
        /*Optional<Expediente> expediente = expedienteDao.findById(id);
        return expediente.map(exp -> expedienteMapper.toExpedienteDto(exp)).orElse(null);*/
        return null;
    }

    @Override
    public ExpedienteDto create(ExpedienteDto expedienteDto) {
        Expediente expediente = expedienteMapper.toExpediente(expedienteDto);
        expedienteDao.save(expediente);
        return expedienteDto;
    }

    @Override
    public ExpedienteDto update(Long id, ExpedienteDto expedienteDto) {
        /*Optional<Expediente> expedienteOpt = expedienteDao.findById(id);
        if (expedienteOpt.isPresent()) {
            Expediente expediente = expedienteOpt.get();
            // Aquí se podrían actualizar los campos que vienen en el DTO
            expediente = expedienteMapper.toExpediente(expedienteDto);
            expediente.setId(id); // Mantener el id
            expedienteDao.save(expediente);
            return expedienteDto;
        }*/
        return null;
    }

    @Override
    public void delete(Long id) {
        expedienteDao.deleteById(id);
    }
}
