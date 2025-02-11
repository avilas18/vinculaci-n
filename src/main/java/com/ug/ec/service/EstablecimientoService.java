package com.ug.ec.service;

import com.ug.ec.dao.EstablecimientoDao;
import com.ug.ec.domain.Establecimiento;
import com.ug.ec.dto.establecimiento.EstablecimientoDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IEstablecimiento;
import com.ug.ec.mapper.EstablecimientoMapper;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class EstablecimientoService implements IEstablecimiento {
    @Autowired
    private EstablecimientoDao establecimientoDao;

    @Autowired
    private EstablecimientoMapper establecimientoMapper;

    @Override
    public List<EstablecimientoDto> getAll() {
    	try {
            List<Establecimiento> establecimientos = establecimientoDao.findAll();
            return establecimientoMapper.toDtos(establecimientos);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public EstablecimientoDto getById(long id) {
        Establecimiento establecimiento = establecimientoDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return establecimientoMapper.toDto(establecimiento);
    }

    @Override
    @Transactional
    public EstablecimientoDto create(EstablecimientoDto dto) {
        try {
            Establecimiento establecimiento = establecimientoMapper.toEntity(dto);
            Establecimiento newEstablecimiento = establecimientoDao.save(establecimiento);

            return establecimientoMapper.toDto(newEstablecimiento);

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
    public EstablecimientoDto update(EstablecimientoDto dto) {
        Establecimiento establecimientoSearch = establecimientoDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Establecimiento beforeUpdate = new Establecimiento();
        BeanUtils.copyProperties(establecimientoSearch, beforeUpdate);

        fieldsUpdate(establecimientoSearch, dto);

        if(!establecimientoSearch.equals(beforeUpdate)) {
            Establecimiento establecimientoUpdate = establecimientoDao.save(establecimientoSearch);
            return establecimientoMapper.toDto(establecimientoUpdate);
        }

        return establecimientoMapper.toDto(establecimientoSearch);

    }

    @Override
    public void fieldsUpdate(Establecimiento destino, EstablecimientoDto origen) {
        Optional.ofNullable(origen.getEstablecimientoSalud()).ifPresent(destino::setEstablecimientoSalud);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
        Optional.of(origen.getUnicodigo()).ifPresent(destino::setUnicodigo);
        Optional.ofNullable(origen.getInstitucionSistema()).ifPresent(destino::setInstitucionSistema);
    }

    @Override
    public void delete(Long id) {
        Establecimiento establecimiento = establecimientoDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        establecimientoDao.deleteById(id);

    }
}
