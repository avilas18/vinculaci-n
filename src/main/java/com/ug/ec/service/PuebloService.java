package com.ug.ec.service;

import com.ug.ec.dao.PuebloDao;
import com.ug.ec.domain.Pueblo;
import com.ug.ec.dto.PuebloDto;
import com.ug.ec.interfaces.IPueblo;
import com.ug.ec.mapper.PuebloMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PuebloService implements IPueblo {
    @Autowired
    private PuebloDao puebloDao;

    @Autowired
    private PuebloMapper puebloMapper;

    @Override
    public List<PuebloDto> getAll() {
        List<Pueblo> pueblos = puebloDao.findAll();
        return puebloMapper.toPuebloDtos(pueblos);
    }

    @Override
    public PuebloDto getById(Long id) {
        Pueblo pueblo = puebloDao.findById(id).orElse(null);
        return (pueblo != null) ? puebloMapper.toPuebloDto(pueblo) : null;
    }

    @Override
    public PuebloDto create(PuebloDto puebloDto) {
        Pueblo pueblo = puebloMapper.toPueblo(puebloDto);
        Pueblo savedPueblo = puebloDao.save(pueblo);
        return puebloMapper.toPuebloDto(savedPueblo);
    }

    @Override
    public PuebloDto update(Long id, PuebloDto puebloDto) {
        Pueblo puebloExistente = puebloDao.findById(id).orElse(null);
        if (puebloExistente != null) {
            puebloExistente.setNombrePueblo(puebloDto.getNombrePueblo());
            Pueblo updatedPueblo = puebloDao.save(puebloExistente);
            return puebloMapper.toPuebloDto(updatedPueblo);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        puebloDao.deleteById(id);
    }
}
