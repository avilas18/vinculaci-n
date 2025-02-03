package com.ug.ec.service;

import com.ug.ec.dao.ParroquiaDao;
import com.ug.ec.domain.Parroquia;
import com.ug.ec.dto.ParroquiaDto;
import com.ug.ec.interfaces.IParroquia;
import com.ug.ec.mapper.ParroquiaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParroquiaService implements IParroquia {
    @Autowired
    private ParroquiaDao parroquiaDao;

    @Autowired
    private ParroquiaMapper parroquiaMapper;

    @Override
    public List<ParroquiaDto> getAll() {
        List<Parroquia> parroquias = parroquiaDao.findAll();
        return parroquiaMapper.toParroquiasDtos(parroquias);
    }

    @Override
    public ParroquiaDto getById(Long id) {
        Parroquia parroquia = parroquiaDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Id de la parroquia no econtrada"));
        return parroquiaMapper.toParroquiaDto(parroquia);
    }

    @Override
    public ParroquiaDto create(ParroquiaDto parroquiaDto) {
        Parroquia parroquia = parroquiaMapper.toParroquia(parroquiaDto);
        Parroquia newParroquia = parroquiaDao.save(parroquia);
        return parroquiaMapper.toParroquiaDto(newParroquia);
    }

    @Override
    public ParroquiaDto update(Long id, ParroquiaDto parroquiaDto) {
        Parroquia parroquia = parroquiaDao.findById(id)
                .orElseThrow(() -> new RuntimeException(""));

        parroquia.setNombreParroquia(parroquiaDto.getNombreParroquia());
        parroquia.setEstado(parroquiaDto.getEstado());

        Parroquia updatedParroquia = parroquiaDao.save(parroquia);

        return parroquiaMapper.toParroquiaDto(updatedParroquia);
    }

    @Override
    public void delete(Long id) {
        if (parroquiaDao.existsById(id)) {
            parroquiaDao.deleteById(id);
        } else {
            throw new RuntimeException("Id de la parroquia no encontrado");
        }
    }
}
