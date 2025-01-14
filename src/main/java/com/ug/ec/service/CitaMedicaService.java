package com.ug.ec.service;

import com.ug.ec.dao.CitaMedicaDao;
import com.ug.ec.domain.CitaMedica;
import com.ug.ec.dto.cita_medica.CitaMedicaDto;
import com.ug.ec.interfaces.ICitaMedica;
import com.ug.ec.mapper.CitaMedicaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaMedicaService implements ICitaMedica {
    @Autowired
    private CitaMedicaDao citaMedicaDao;

    @Autowired
    private CitaMedicaMapper citaMedicaMapper;

    @Override
    public List<CitaMedicaDto> getAll() {
        List<CitaMedica> citaMedicas = citaMedicaDao.findAll();

        if(citaMedicas.isEmpty()) return null;

        return citaMedicaMapper.toCitaMedicaDtos(citaMedicas);
    }

    @Override
    public CitaMedicaDto getById(Long id) {
        CitaMedica citaMedica = citaMedicaDao.findById(id)
                .orElse(null);

        if(citaMedica == null) return null;

        return citaMedicaMapper.toCitaMedicaDto(citaMedica);
    }

    @Override
    public CitaMedicaDto create(CitaMedicaDto citaMedicaDto) {
        CitaMedica citaMedica = citaMedicaMapper.toCitaMedica(citaMedicaDto);
        CitaMedica newCitaMedica = citaMedicaDao.save(citaMedica);

        return citaMedicaMapper.toCitaMedicaDto(newCitaMedica);
    }

    @Override
    public CitaMedicaDto update(CitaMedicaDto citaMedicaDto) {
        boolean isPresent = citaMedicaDao.findById(citaMedicaDto.getId()).isPresent();

        if(!isPresent) return null;

        CitaMedica citaMedica = citaMedicaMapper.toCitaMedica(citaMedicaDto);
        CitaMedica citaMedicaUpdate = citaMedicaDao.save(citaMedica);

        return citaMedicaMapper.toCitaMedicaDto(citaMedicaUpdate);
    }

    @Override
    public void delete(Long id) {
        CitaMedica citaMedica = citaMedicaDao.findById(id).orElse(null);

        if (citaMedica == null) return;

        citaMedicaDao.delete(citaMedica);
    }
}
