package com.ug.ec.service;

import com.ug.ec.dao.AutoidentificacionEtnicaDao;
import com.ug.ec.dao.PacienteDao;
import com.ug.ec.domain.AutoidentificacionEtnica;
import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaCreateDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaSearchDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IAutoidentificacionEtnica;
import com.ug.ec.mapper.AutoidentificacionEtnicaMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AutoidentificacionEtnicaService implements IAutoidentificacionEtnica {

    @Autowired
    private AutoidentificacionEtnicaDao identidadEtnicaDao;
    @Autowired
    private PacienteDao pacienteDao;

    @Autowired
    private AutoidentificacionEtnicaMapper identidadEtnicaMapper;

    @Override
    public List<IdentidadEtnicaDto> getAll() {
        try {
            List<AutoidentificacionEtnica> autoidentificaciones = identidadEtnicaDao.findAll();

            return identidadEtnicaMapper.toDtos(autoidentificaciones);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }

    }

    @Override
    public IdentidadEtnicaSearchDto getById(Long id) {
        AutoidentificacionEtnica autoidentificacionEtnica = identidadEtnicaDao
                .findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return identidadEtnicaMapper
                .toSearchDto(autoidentificacionEtnica);
    }

    @Override
    @Transactional
    public IdentidadEtnicaDto create(IdentidadEtnicaCreateDto dto) {
        Paciente paciente = pacienteDao.findById(
                dto.getPaciente()
        ).orElseThrow(
                () -> new CustomRuntimeException(
                        "El paciente ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                )
        );

        AutoidentificacionEtnica autoidentificacionEtnica = identidadEtnicaMapper
                .toEntity(dto);

        autoidentificacionEtnica.setPaciente(paciente);

        AutoidentificacionEtnica newAutoidentificacionEtnica = identidadEtnicaDao
                .save(autoidentificacionEtnica);
        return identidadEtnicaMapper
                .toDto(newAutoidentificacionEtnica);
    }

    @Override
    @Transactional
    public IdentidadEtnicaDto update(IdentidadEtnicaUpdateDto dto) {
        AutoidentificacionEtnica identidadEtnicaSearch = identidadEtnicaDao
                .findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        AutoidentificacionEtnica beforeUpdate = new AutoidentificacionEtnica();
        BeanUtils.copyProperties(identidadEtnicaSearch, beforeUpdate);

        fieldsUpdate(identidadEtnicaSearch, dto);

        if(!identidadEtnicaSearch.equals(beforeUpdate)) {
            AutoidentificacionEtnica identidadEtnicaUpdate = identidadEtnicaDao
                    .save(identidadEtnicaSearch);

            return identidadEtnicaMapper.toDto(identidadEtnicaUpdate);
        }

        return identidadEtnicaMapper.toDto(identidadEtnicaSearch);
    }

    @Override
    public void fieldsUpdate(
            AutoidentificacionEtnica destino,
            IdentidadEtnicaUpdateDto origen
    ) {
        Optional.ofNullable(origen.getNombreIdentidadEtnica())
                .ifPresent(destino::setNombreIdentidadEtnica);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
        Optional.ofNullable(origen.getPaciente()).ifPresent(id -> {
            destino.setPaciente(
                    pacienteDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El paciente ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                            )
                    )
            );
        });

    }

    @Override
    public void delete(Long id) {
        AutoidentificacionEtnica identidadEtnica = identidadEtnicaDao
                .findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        identidadEtnicaDao.delete(identidadEtnica);
    }
}