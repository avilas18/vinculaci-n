package com.ug.ec.service;

import com.ug.ec.dao.CitaMedicaDao;
import com.ug.ec.domain.CitaMedica;
import com.ug.ec.dto.cita_medica.CitaMedicaDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.ICitaMedica;
import com.ug.ec.mapper.CitaMedicaMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CitaMedicaService implements ICitaMedica {
    @Autowired
    private CitaMedicaDao citaMedicaDao;

    @Autowired
    private CitaMedicaMapper citaMedicaMapper;

    @Override
    public List<CitaMedicaDto> getAll() {
        try {
            List<CitaMedica> citaMedicas = citaMedicaDao.findAll();

            return citaMedicaMapper.toDtos(citaMedicas);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }

    }

    @Override
    public CitaMedicaDto getById(Long id) {
        CitaMedica citaMedica = citaMedicaDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return citaMedicaMapper.toDto(citaMedica);
    }

    @Override
    @Transactional
    public CitaMedicaDto create(CitaMedicaDto dto) {
        try {
            CitaMedica citaMedica = citaMedicaMapper.toEntity(dto);
            CitaMedica newCitaMedica = citaMedicaDao.save(citaMedica);

            return citaMedicaMapper.toDto(newCitaMedica);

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
    public CitaMedicaDto update(CitaMedicaDto dto) {
        CitaMedica citaMedicaSearch = citaMedicaDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        CitaMedica beforeUpdate = new CitaMedica();
        BeanUtils.copyProperties(citaMedicaSearch, beforeUpdate);

        fieldsUpdate(citaMedicaSearch, dto);

        if(!citaMedicaSearch.equals(beforeUpdate)) {
            CitaMedica citaMedicaUpdate = citaMedicaDao.save(citaMedicaSearch);
            return citaMedicaMapper.toDto(citaMedicaUpdate);
        }

        return citaMedicaMapper.toDto(citaMedicaSearch);
    }

    @Override
    public void fieldsUpdate(CitaMedica destino, CitaMedicaDto origen) {
        Optional.ofNullable(origen.getMotivoConsulta()).ifPresent(destino::setMotivoConsulta);
        Optional.ofNullable(origen.getFechaCita()).ifPresent(destino::setFechaCita);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
    }

    @Override
    public void delete(Long id) {
        CitaMedica citaMedica = citaMedicaDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        citaMedicaDao.delete(citaMedica);
    }
}
