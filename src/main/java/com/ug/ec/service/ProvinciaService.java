package com.ug.ec.service;

import com.ug.ec.dao.ProvinciaDao;
import com.ug.ec.domain.Provincia;
import com.ug.ec.dto.ProvinciaDto;
import com.ug.ec.interfaces.IProvincia;
import com.ug.ec.mapper.ProvinciaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProvinciaService implements IProvincia {
    @Autowired
    private ProvinciaDao provinciaDao;

    @Autowired
    private ProvinciaMapper provinciaMapper;

    @Override
    public List<ProvinciaDto> getAll() {
        List<Provincia> provincias = provinciaDao.findAll();
        return provinciaMapper.toProvinciasDtos(provincias);
    }

    @Override
    public ProvinciaDto getById(Long id) {
        Optional<Provincia> optionalProvincia = provinciaDao.findById(id);
        if (optionalProvincia.isPresent()) {
            return provinciaMapper.toProvinciaDto(optionalProvincia.get());
        } else {
            throw new RuntimeException("Provincia no encontrada con ID: " + id);
        }
    }

    @Override
    public ProvinciaDto create(ProvinciaDto provinciaDto) {
        Provincia provincia = provinciaMapper.toProvincia(provinciaDto);
        Provincia savedProvincia = provinciaDao.save(provincia);
        return provinciaMapper.toProvinciaDto(savedProvincia);
    }

    @Override
    public ProvinciaDto update(Long id, ProvinciaDto provinciaDto) {
        Optional<Provincia> optionalProvincia = provinciaDao.findById(id);
        if (optionalProvincia.isPresent()) {
            Provincia provinciaToUpdate = optionalProvincia.get();
            provinciaToUpdate.setNombreProvincia(provinciaDto.getNombreProvincia());
            provinciaToUpdate.setEstado(provinciaDto.getEstado());
            Provincia updatedProvincia = provinciaDao.save(provinciaToUpdate);
            return provinciaMapper.toProvinciaDto(updatedProvincia);
        } else {
            throw new RuntimeException("No se puede actualizar. Provincia no encontrada con ID: " + id);
        }
    }

    @Override
    public void delete(Long id) {
        if (provinciaDao.existsById(id)) {
            provinciaDao.deleteById(id);
        } else {
            throw new RuntimeException("No se puede eliminar. Provincia no encontrada con ID: " + id);
        }
    }
}
