package com.ug.ec.service;

import com.ug.ec.dao.ExpedienteDao;
import com.ug.ec.dao.ExpedienteDiagnosticoDao;
import com.ug.ec.dao.MedicoDao;
import com.ug.ec.domain.Expediente;
import com.ug.ec.domain.ExpedienteDiagnostico;
import com.ug.ec.domain.Medico;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoCreateDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoSearchDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IExpedienteDiagnostico;
import com.ug.ec.mapper.ExpedienteDiagnosticoMapper;
import com.ug.ec.config.ApiUrlsConfig; // Importando la configuración de las URLs
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ExpedienteDiagnosticoService implements IExpedienteDiagnostico {
    @Autowired
    private ExpedienteDiagnosticoDao expedienteDiagnosticoDao;

    @Autowired
    private ExpedienteDao expedienteDao;

    @Autowired
    private MedicoDao medicoDao;

    @Autowired
    private ExpedienteDiagnosticoMapper expedienteDiagnosticoMapper;

    private static final String API_EXPEDIENTEDIAGNOSTICO_URL = ApiUrlsConfig.API_EXPEDIENTEDIAGNOSTICO_URL;  // Usando la base URL configurada

    @Override
    public List<ExpedienteDiagnosticoDto> getAll() {
        try {
            List<ExpedienteDiagnostico> expedienteDiagnosticos = expedienteDiagnosticoDao.findAll();
            return expedienteDiagnosticoMapper.toDtos(expedienteDiagnosticos);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public ExpedienteDiagnosticoSearchDto getById(Long id) {
        ExpedienteDiagnostico expedienteDiagnostico = expedienteDiagnosticoDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return expedienteDiagnosticoMapper.toSearchDto(expedienteDiagnostico);
    }

    @Override
    @Transactional
    public ExpedienteDiagnosticoDto create(ExpedienteDiagnosticoCreateDto dto) {
        Expediente expediente = expedienteDao.findById(dto.getExpediente())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "El expediente ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Medico medico = medicoDao.findById(dto.getMedico())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "El medico ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        ExpedienteDiagnostico expedienteDiagnostico = expedienteDiagnosticoMapper.toEntity(dto);
        expedienteDiagnostico.setExpediente(expediente);
        expedienteDiagnostico.setMedico(medico);

        ExpedienteDiagnostico newExpedienteDiagnostico = expedienteDiagnosticoDao.save(expedienteDiagnostico);

        return expedienteDiagnosticoMapper.toDto(newExpedienteDiagnostico);
    }

    @Override
    @Transactional
    public ExpedienteDiagnosticoDto update(ExpedienteDiagnosticoUpdateDto dto) {
        ExpedienteDiagnostico expedienteDiagnosticoSearch = expedienteDiagnosticoDao.findById(dto.getId())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        ExpedienteDiagnostico beforeUpdate = new ExpedienteDiagnostico();
        BeanUtils.copyProperties(expedienteDiagnosticoSearch,  beforeUpdate);

        fieldsUpdate(expedienteDiagnosticoSearch, dto);

        if(!expedienteDiagnosticoSearch.equals(beforeUpdate)) {
            ExpedienteDiagnostico expedienteDiagnosticoUpdate = expedienteDiagnosticoDao.save(
                    expedienteDiagnosticoSearch
            );
            return expedienteDiagnosticoMapper.toDto(expedienteDiagnosticoUpdate);
        }

        return expedienteDiagnosticoMapper.toDto(expedienteDiagnosticoSearch);
    }

    @Override
    public void fieldsUpdate(ExpedienteDiagnostico destino, ExpedienteDiagnosticoUpdateDto origen) {
        Optional.ofNullable(origen.getMedico()).ifPresent(id -> {
            destino.setMedico(
                    medicoDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                    "El medico ingresado no existe",
                                    HttpStatus.NOT_FOUND,
                                    "404"
                            )
                    )
            );
        });

        Optional.ofNullable(origen.getExpediente()).ifPresent(id -> {
            destino.setExpediente(
                    expedienteDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                    "El expediente ingresado no existe",
                                    HttpStatus.NOT_FOUND,
                                    "404"
                            )
                    )
            );
        });

        Optional.ofNullable(origen.getAltura()).ifPresent(destino::setAltura);
        Optional.ofNullable(origen.getEdad()).ifPresent(destino::setEdad);
        Optional.ofNullable(origen.getPeso()).ifPresent(destino::setPeso);
        Optional.ofNullable(origen.getPresionArterial()).ifPresent(destino::setPresionArterial);
    }

    @Override
    public void delete(Long id) {
        ExpedienteDiagnostico expedienteDiagnostico = expedienteDiagnosticoDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );
        expedienteDiagnosticoDao.delete(expedienteDiagnostico);
    }
}
