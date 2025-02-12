package com.ug.ec.service;

import com.ug.ec.dao.BarrioDao;
import com.ug.ec.dao.ParroquiaDao;
import com.ug.ec.domain.Barrio;
import com.ug.ec.domain.Parroquia;
import com.ug.ec.dto.barrio.BarrioCreateDto;
import com.ug.ec.dto.barrio.BarrioDto;
import com.ug.ec.dto.barrio.BarrioUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IBarrio;
import com.ug.ec.mapper.BarrioMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BarrioService implements IBarrio {

    @Autowired
    private BarrioDao barrioDao;
    @Autowired
    private ParroquiaDao parroquiaDao;

    @Autowired
    private BarrioMapper barrioMapper;

    @Override
    public List<BarrioDto> getAll() {
        try {
            List<Barrio> barrios = barrioDao.findAll();

            return barrioMapper.toDtos(barrios);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }

    }

    @Override
    public BarrioDto getById(Long id) {
        Barrio barrio = barrioDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return barrioMapper.toDto(barrio);
    }

    @Override
    @Transactional
    public BarrioDto create(BarrioCreateDto dto) {
        Parroquia parroquia = parroquiaDao.findById(
                dto.getParroquia()
        ).orElseThrow(
                () -> new CustomRuntimeException(
                        "La parroquia ingresada no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                )
        );

        Barrio barrio = barrioMapper.toEntity(dto);

        barrio.setParroquia(parroquia);

        Barrio newBarrio = barrioDao.save(barrio);
        return barrioMapper.toDto(newBarrio);
    }

    @Override
    @Transactional
    public BarrioDto update(BarrioUpdateDto dto) {
        Barrio barrioSearch = barrioDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Barrio beforeUpdate = new Barrio();
        BeanUtils.copyProperties(barrioSearch, beforeUpdate);

        fieldsUpdate(barrioSearch, dto);

        if(!barrioSearch.equals(beforeUpdate)) {
            Barrio barrioUpdate = barrioDao.save(barrioSearch);

            return barrioMapper.toDto(barrioUpdate);
        }

        return barrioMapper.toDto(barrioSearch);
    }

    @Override
    public void fieldsUpdate(Barrio destino, BarrioUpdateDto origen) {
        Optional.ofNullable(origen.getParroquia()).ifPresent(id -> {
            destino.setParroquia(
                    parroquiaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "La parroquia ingresada no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                            )
                    )
            );
        });
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
        Optional.ofNullable(origen.getNombreBarrio()).ifPresent(destino::setNombreBarrio);
    }

    @Override
    public void delete(Long id) {
        Barrio barrio = barrioDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        barrioDao.delete(barrio);
    }
}