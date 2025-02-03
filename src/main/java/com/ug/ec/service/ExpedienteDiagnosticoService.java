package com.ug.ec.service;

import com.ug.ec.dao.ExpedienteDiagnosticoDao;
import com.ug.ec.domain.ExpedienteDiagnostico;
import com.ug.ec.dto.ExpedienteDiagnosticoDto;
import com.ug.ec.interfaces.IExpedienteDiagnostico;
import com.ug.ec.mapper.ExpedienteDiagnosticoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExpedienteDiagnosticoService implements IExpedienteDiagnostico {
    @Autowired
    private ExpedienteDiagnosticoDao expedienteDiagnosticoDao;

    @Autowired
    private ExpedienteDiagnosticoMapper expedienteDiagnosticoMapper;

    @Override
    public List<ExpedienteDiagnosticoDto> getAll() {
        List<ExpedienteDiagnostico> expedienteDiagnosticos = expedienteDiagnosticoDao.findAll();
        return expedienteDiagnosticoMapper.toExpedienteDiagnosticoDtos(expedienteDiagnosticos);
    }

    @Override
    public ExpedienteDiagnosticoDto getById(Long id) {
        Optional<ExpedienteDiagnostico> expedienteDiagnostico = expedienteDiagnosticoDao.findById(id);
        return expedienteDiagnostico.map(expediente -> expedienteDiagnosticoMapper.toExpedienteDiagnosticoDto(expediente)).orElse(null);
    }

    @Override
    public ExpedienteDiagnosticoDto create(ExpedienteDiagnosticoDto expedienteDiagnosticoDto) {
        ExpedienteDiagnostico expedienteDiagnostico = expedienteDiagnosticoMapper.toExpedienteDiagnostico(expedienteDiagnosticoDto);
        expedienteDiagnosticoDao.save(expedienteDiagnostico);
        return expedienteDiagnosticoDto;
    }

    @Override
    public ExpedienteDiagnosticoDto update(Long id, ExpedienteDiagnosticoDto expedienteDiagnosticoDto) {
       /* Optional<ExpedienteDiagnostico> expedienteDiagnosticoOpt = expedienteDiagnosticoDao.findById(id);
        if (expedienteDiagnosticoOpt.isPresent()) {
            ExpedienteDiagnostico expedienteDiagnostico = expedienteDiagnosticoOpt.get();

            expedienteDiagnostico = expedienteDiagnosticoMapper.toExpedienteDiagnostico(expedienteDiagnosticoDto);
            expedienteDiagnostico.setId(id);
            expedienteDiagnosticoDao.save(expedienteDiagnostico);
            return expedienteDiagnosticoDto;
        }*/
        return null;
    }

    @Override
    public void delete(Long id) {
        expedienteDiagnosticoDao.deleteById(id);
    }
}
