package com.ug.ec.service;

import com.ug.ec.dao.PermisoDao;
import com.ug.ec.domain.Permiso;
import com.ug.ec.dto.permiso.PermisoDto;
import com.ug.ec.dto.permiso.PermisoNameDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IPermiso;
import com.ug.ec.mapper.PermisoMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PermisoService implements IPermiso {
    @Autowired
    private PermisoDao permisoDao;

    @Autowired
    private PermisoMapper permisoMapper;

    @Override
    public List<PermisoDto> getAll() {
        try {
            List<Permiso> permisos = permisoDao.findAll();

            return permisoMapper.toPermisosDtos(permisos);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public PermisoNameDto getById(Long id) {
        Permiso permiso = permisoDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return permisoMapper.toSearchDto(permiso);
    }

    @Override
    @Transactional
    public PermisoDto create(PermisoDto dto) {
        try {
            Permiso permiso = permisoMapper.toEntity(dto);
            Permiso newPermiso = permisoDao.save(permiso);

            return permisoMapper.toDto(newPermiso);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    @Transactional
    public PermisoDto update(PermisoDto dto) {
        Permiso permisoSearch = permisoDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Permiso beforeUpdate = new Permiso();
        BeanUtils.copyProperties(permisoSearch, beforeUpdate);

        fieldsUpdate(permisoSearch, dto);

        if(!permisoSearch.equals(beforeUpdate)) {
            Permiso permisoUpdate = permisoDao.save(permisoSearch);
            return permisoMapper.toDto(permisoUpdate);
        }

        return permisoMapper.toDto(permisoSearch);

    }

    @Override
    public void fieldsUpdate(Permiso destino, PermisoDto origen) {
        Optional.ofNullable(origen.getName()).ifPresent(destino::setName);
    }

    @Override
    public void delete(Long id) {
        Permiso permiso = permisoDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        permisoDao.delete(permiso);

    }
}
