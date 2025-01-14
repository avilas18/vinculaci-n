package com.ug.ec.service;

import com.ug.ec.dao.BarrioDao;
import com.ug.ec.dao.ParroquiaDao;
import com.ug.ec.domain.Barrio;
import com.ug.ec.domain.Parroquia;
import com.ug.ec.dto.BarrioDto;
import com.ug.ec.dto.ParroquiaDto;
import com.ug.ec.interfaces.IBarrio;
import com.ug.ec.mapper.BarrioMapper;
import com.ug.ec.mapper.ParroquiaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BarrioService implements IBarrio {

    @Autowired
    private BarrioDao barrioDao;
    @Autowired
    private ParroquiaDao parroquiaDao;

    @Autowired
    private BarrioMapper barrioMapper;
    @Autowired
    private ParroquiaMapper parroquiaMapper;

    @Override
    public List<BarrioDto> getAll() {
        List<Barrio> barrios = barrioDao.findAll();

        if (barrios.isEmpty()) {
            return null;
        }

        return barrioMapper.toBarrioDtos(barrios);
    }

    @Override
    public BarrioDto getById(Long id) {
        Barrio barrio = barrioDao.findById(id).orElse(null);

        if (barrio == null) return null;

        return barrioMapper.toBarrioDto(barrio);
    }

    @Override
    @Transactional
    public BarrioDto create(BarrioDto barrioDto) {
        Parroquia parroquia = parroquiaDao.findById(
                barrioDto.getParroquia().getId()
        ).orElse(null);

        Barrio barrio = barrioMapper.toBarrio(barrioDto);

        barrio.setParroquia(parroquia);

        Barrio newBarrio = barrioDao.save(barrio);
        return barrioMapper.toBarrioDto(newBarrio);
    }

    @Override
    @Transactional
    public BarrioDto update(BarrioDto barrioDto) {
        boolean isPresent = barrioDao.findById(barrioDto.getId()).isPresent();

        if (!isPresent) return null;

        Barrio barrio = barrioMapper.toBarrio(barrioDto);

        Parroquia parroquia = parroquiaDao.findById(
                barrioDto.getParroquia().getId()
        ).orElse(null);

        if(parroquia != null) {
            ParroquiaDto parroquiaDto = barrioDto.getParroquia();
            barrio.setParroquia(parroquiaMapper.toParroquia(parroquiaDto));
        }

        Barrio barrioUpdate = barrioDao.save(barrio);

        return barrioMapper.toBarrioDto(barrioUpdate);
    }

    @Override
    public void delete(Long id) {
        if (barrioDao.existsById(id)) {
            barrioDao.deleteById(id);
        }
    }
}