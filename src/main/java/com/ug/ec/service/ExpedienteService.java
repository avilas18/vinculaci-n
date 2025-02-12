package com.ug.ec.service;

import com.ug.ec.dao.ExpedienteDao;
import com.ug.ec.dao.PacienteDao;
import com.ug.ec.domain.Expediente;
import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.expediente.ExpedienteCreateDto;
import com.ug.ec.dto.expediente.ExpedienteDto;
import com.ug.ec.dto.expediente.ExpedienteSearchDto;
import com.ug.ec.dto.expediente.ExpedienteUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IExpediente;
import com.ug.ec.mapper.ExpedienteMapper;
import com.ug.ec.config.ApiUrlsConfig; // Importando la configuración de las URLs
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ExpedienteService implements IExpediente {
    @Autowired
    private ExpedienteDao expedienteDao;

    @Autowired
    private PacienteDao pacienteDao;

    @Autowired
    private ExpedienteMapper expedienteMapper;

    private static final String API_EXPEDIENTE_URL = ApiUrlsConfig.API_EXPEDIENTE_URL;  // Usando la base URL configurada

    @Override
    public List<ExpedienteDto> getAll() {
        try {
            List<Expediente> expedientes = expedienteDao.findAll();
            return expedienteMapper.toDtos(expedientes);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public ExpedienteSearchDto getById(Long id) {
        Expediente expediente = expedienteDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return expedienteMapper.toSearchDto(expediente);
    }

    @Override
    @Transactional
    public ExpedienteDto create(ExpedienteCreateDto dto) {
        Paciente paciente = pacienteDao.findById(dto.getPaciente())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "El paciente ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Expediente expediente = expedienteMapper.toEntity(dto);
        expediente.setPaciente(paciente);

        Expediente newExpediente = expedienteDao.save(expediente);

        return expedienteMapper.toDto(newExpediente);
    }

    @Override
    @Transactional
    public ExpedienteDto update(ExpedienteUpdateDto dto) {
        Expediente expedienteSearch = expedienteDao.findById(dto.getId())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Expediente beforeUpdate = new Expediente();
        BeanUtils.copyProperties(expedienteSearch, beforeUpdate);

        fieldUpdate(expedienteSearch, dto);

        if(!expedienteSearch.equals(beforeUpdate)) {
            Expediente expedienteUpdate = expedienteDao.save(expedienteSearch);
            return expedienteMapper.toDto(expedienteUpdate);
        }

        return expedienteMapper.toDto(expedienteSearch);
    }

    @Override
    public void fieldUpdate(Expediente destino, ExpedienteUpdateDto origen) {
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
        Optional.ofNullable(origen.getObservaciones()).ifPresent(destino::setObservaciones);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
    }

    @Override
    public void delete(Long id) {
        Expediente expediente = expedienteDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        expedienteDao.delete(expediente);
    }
}
