package com.ug.ec.service;

import com.ug.ec.dao.CantonDao;
import com.ug.ec.dao.ProvinciaDao;
import com.ug.ec.domain.Canton;
import com.ug.ec.domain.Provincia;
import com.ug.ec.dto.CantonDto;
import com.ug.ec.dto.ProvinciaDto;
import com.ug.ec.interfaces.ICanton;
import com.ug.ec.mapper.CantonMapper;
import com.ug.ec.mapper.ProvinciaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CantonService implements ICanton {

    @Autowired
    private CantonDao cantonDao;
    @Autowired
    private ProvinciaDao provinciaDao;

    @Autowired
    private CantonMapper cantonMapper;
    @Autowired
    private ProvinciaMapper provinciaMapper;

    @Override
    public List<CantonDto> getAll() {
        List<Canton> cantones = cantonDao.findAll();

        if (cantones.isEmpty()) {
            return null;
        }

        return cantonMapper.toCantonDtos(cantones);
    }

    @Override
    public CantonDto getById(Long id) {
        Canton canton = cantonDao.findById(id).orElse(null);

        if (canton == null) {
            return null;
        }

        return cantonMapper.toCantonDto(canton);
    }

    @Override
    @Transactional
    public CantonDto create(CantonDto cantonDto) {
        // BUSCAMOS LA RELACION CON PROVINCIA
        Provincia provincia = provinciaDao.findById(
                cantonDto.getProvincia().getId()
        ).orElse(null);

        // MAPEAMOS CANTONDTO CON CANTON
        Canton canton = cantonMapper.toCanton(cantonDto);

        // SETEAMOS LAS RELACIONES
        canton.setProvincia(provincia);

        // GUARDAMOS EL NUEVO CANTON
        Canton newCanton = cantonDao.save(canton);

        // RETORNAMOS EL CANTON MAPEADO
        return cantonMapper.toCantonDto(newCanton);
    }

    @Override
    @Transactional
    public CantonDto update(CantonDto cantonDto) {
        boolean isPresent = cantonDao.findById(cantonDto.getId()).isPresent();

        if (!isPresent) return null;

        Canton canton = cantonMapper.toCanton(cantonDto);

        // BUSCAMOS RELACIONES
        Provincia provincia = provinciaDao.findById(
                cantonDto.getProvincia().getId()
        ).orElse(null);

        if(provincia != null) {
            ProvinciaDto provinciaDto = cantonDto.getProvincia();
            canton.setProvincia(provinciaMapper.toProvincia(provinciaDto));
        }

        Canton cantonUpdate = cantonDao.save(canton);

        return cantonMapper.toCantonDto(cantonUpdate);
    }

    @Override
    public void delete(Long id) {
        if (cantonDao.existsById(id)) {
            cantonDao.deleteById(id);
        }
    }
}