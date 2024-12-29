package com.ug.ec.service;

import com.ug.ec.dao.AutoidentificacionEtnicaDao;
import com.ug.ec.domain.AutoidentificacionEtnica;
import com.ug.ec.dto.AutoidentificacionEtnicaDto;
import com.ug.ec.interfaces.IAutoidentificacionEtnica;
import com.ug.ec.mapper.AutoidentificacionEtnicaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutoidentificacionEtnicaService implements IAutoidentificacionEtnica {

    @Autowired
    private AutoidentificacionEtnicaDao autoidentificacionEtnicaDao;

    @Autowired
    private AutoidentificacionEtnicaMapper autoidentificacionEtnicaMapper;

    @Override
    public List<AutoidentificacionEtnicaDto> getAll() {
        List<AutoidentificacionEtnica> autoidentificaciones = autoidentificacionEtnicaDao.findAll();

        if (autoidentificaciones.isEmpty()) return null;

        return autoidentificacionEtnicaMapper.toAutoidentificacionEtnicaDtos(autoidentificaciones);
    }

    @Override
    public AutoidentificacionEtnicaDto getById(Long id) {
        AutoidentificacionEtnica autoidentificacionEtnica = autoidentificacionEtnicaDao.findById(id)
                .orElse(null);

        if (autoidentificacionEtnica == null) return null;

        return autoidentificacionEtnicaMapper.toAutoidentificacionEtnicaDto(autoidentificacionEtnica);
    }

    @Override
    public AutoidentificacionEtnicaDto create(AutoidentificacionEtnicaDto autoidentificacionEtnicaDto) {
        AutoidentificacionEtnica autoidentificacionEtnica = autoidentificacionEtnicaMapper.toAutoidentificacionEtnica(autoidentificacionEtnicaDto);
        AutoidentificacionEtnica newAutoidentificacionEtnica = autoidentificacionEtnicaDao.save(autoidentificacionEtnica);
        return autoidentificacionEtnicaMapper.toAutoidentificacionEtnicaDto(newAutoidentificacionEtnica);
    }

    @Override
    public AutoidentificacionEtnicaDto update(AutoidentificacionEtnicaDto autoidentificacionEtnicaDto) {
        boolean isPresent = autoidentificacionEtnicaDao.findById(autoidentificacionEtnicaDto.getId()).isPresent();

        if (!isPresent) return null;

        AutoidentificacionEtnica autoidentificacionEtnica = autoidentificacionEtnicaMapper.toAutoidentificacionEtnica(autoidentificacionEtnicaDto);
        AutoidentificacionEtnica autoidentificacionEtnicaUpdate = autoidentificacionEtnicaDao.save(autoidentificacionEtnica);

        return autoidentificacionEtnicaMapper.toAutoidentificacionEtnicaDto(autoidentificacionEtnicaUpdate);
    }

    @Override
    public void delete(Long id) {
        if (autoidentificacionEtnicaDao.existsById(id)) {
            autoidentificacionEtnicaDao.deleteById(id);
        }
    }
}