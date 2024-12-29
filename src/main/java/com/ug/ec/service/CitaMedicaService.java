package com.ug.ec.service;

import com.ug.ec.dao.CitaMedicaDao;
import com.ug.ec.dto.CitaMedicaDto;
import com.ug.ec.interfaces.ICitaMedica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaMedicaService implements ICitaMedica {
    @Autowired
    private CitaMedicaDao citaMedicaDao;

    @Override
    public List<CitaMedicaDto> getAll() {
        return List.of();
    }

    @Override
    public CitaMedicaDto getById(Long id) {
        return null;
    }

    @Override
    public CitaMedicaDto create(CitaMedicaDto citaMedicaDto) {
        return null;
    }

    @Override
    public CitaMedicaDto update(Long id, CitaMedicaDto citaMedicaDto) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
