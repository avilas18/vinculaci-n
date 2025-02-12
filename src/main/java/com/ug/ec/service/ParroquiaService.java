package com.ug.ec.service;

import com.fasterxml.jackson.databind.util.BeanUtil;
import com.ug.ec.dao.CantonDao;
import com.ug.ec.dao.ParroquiaDao;
import com.ug.ec.domain.Canton;
import com.ug.ec.domain.Parroquia;
import com.ug.ec.dto.canton.CantonDto;
import com.ug.ec.dto.parroquia.ParroquiaCreateDto;
import com.ug.ec.dto.parroquia.ParroquiaDto;
import com.ug.ec.dto.parroquia.ParroquiaSearchDto;
import com.ug.ec.dto.parroquia.ParroquiaUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IParroquia;
import com.ug.ec.mapper.CantonMapper;
import com.ug.ec.mapper.ParroquiaMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ParroquiaService implements IParroquia {
    @Autowired
    private ParroquiaDao parroquiaDao;
    @Autowired
    private CantonDao cantonDao;

    @Autowired
    private ParroquiaMapper parroquiaMapper;

    @Override
    public List<ParroquiaDto> getAll() {
        try {
            List<Parroquia> parroquias = parroquiaDao.findAll();
            return parroquiaMapper.toDtos(parroquias);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public ParroquiaSearchDto getById(Long id) {
        Parroquia parroquia = parroquiaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return parroquiaMapper.toSearchDto(parroquia);
    }

    @Override
    @Transactional
    public ParroquiaDto create(ParroquiaCreateDto dto) {
        Canton canton = cantonDao.findById(dto.getCanton())
                .orElseThrow(() -> new CustomRuntimeException(
                        "El canton ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Parroquia parroquia = parroquiaMapper.toEntity(dto);
        parroquia.setCanton(canton);

        Parroquia newParroquia = parroquiaDao.save(parroquia);
        return parroquiaMapper.toDto(newParroquia);
    }

    @Override
    @Transactional
    public ParroquiaDto update(ParroquiaUpdateDto dto) {
        Parroquia parroquiaSearch = parroquiaDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Parroquia beforeUpdate = new Parroquia();
        BeanUtils.copyProperties(parroquiaSearch, beforeUpdate);

        fieldsUpdate(parroquiaSearch, dto);

        if(!parroquiaSearch.equals(beforeUpdate)) {
            Parroquia parroquiaUpdate = parroquiaDao.save(parroquiaSearch);
            return parroquiaMapper.toDto(parroquiaUpdate);
        }

        return parroquiaMapper.toDto(parroquiaSearch);
    }

    @Override
    public void fieldsUpdate(Parroquia destino, ParroquiaUpdateDto origen) {
        Optional.ofNullable(origen.getCanton()).ifPresent(id -> {
            destino.setCanton(
                    cantonDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                    "El canton ingresado no existe",
                                    HttpStatus.NOT_FOUND,
                                    "404"
                            )
                    )
            );
        });

        Optional.ofNullable(origen.getNombreParroquia()).ifPresent(destino::setNombreParroquia);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
    }

    @Override
    public void delete(Long id) {
        Parroquia parroquia = parroquiaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        parroquiaDao.delete(parroquia);
    }
}
