package com.ug.ec.service;

import com.ug.ec.dao.PermisoDao;
import com.ug.ec.domain.Permiso;
import com.ug.ec.dto.PermisoDto;
import com.ug.ec.interfaces.IPermiso;
import com.ug.ec.mapper.PermisoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PermisoService implements IPermiso {
    @Autowired
    private PermisoDao permisoDao;

    @Autowired
    private PermisoMapper permisoMapper;

    @Override
    public List<PermisoDto> getAll() {
        List<Permiso> permisos = permisoDao.findAll();

        if(permisos.isEmpty()) return null;

        return permisoMapper.toPermisosDtos(permisos);
    }

    @Override
    public PermisoDto getById(Long id) {
        Permiso permiso = permisoDao.findById(id)
                .orElse(null);

        if(permiso == null) return null;

        return permisoMapper.toPermisoDto(permiso);
    }

    @Override
    @Transactional
    public PermisoDto create(PermisoDto permisoDto) {
        Permiso permiso = permisoMapper.toPermiso(permisoDto);
        Permiso newPermiso = permisoDao.save(permiso);

        return permisoMapper.toPermisoDto(newPermiso);
    }

    @Override
    @Transactional
    public PermisoDto update(PermisoDto permisoDto) {
        boolean isPresent = permisoDao.findById(permisoDto.getId()).isPresent();

        if(!isPresent) return null;

        Permiso permiso = permisoMapper.toPermiso(permisoDto);
        Permiso permisoUpdate = permisoDao.save(permiso);

        return permisoMapper.toPermisoDto(permisoUpdate);
    }

    @Override
    public void delete(Long id) {
        Permiso permiso = permisoDao.findById(id).orElse(null);

        if(permiso == null) return;

        permisoDao.delete(permiso);

    }
}
