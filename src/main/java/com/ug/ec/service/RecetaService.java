package com.ug.ec.service;

import com.ug.ec.dao.ExpedienteDiagnosticoDao;
import com.ug.ec.dao.PacienteDao;
import com.ug.ec.dao.RecetaDao;
import com.ug.ec.domain.ExpedienteDiagnostico;
import com.ug.ec.domain.Paciente;
import com.ug.ec.domain.Receta;
import com.ug.ec.dto.receta.RecetaCreateDto;
import com.ug.ec.dto.receta.RecetaDto;
import com.ug.ec.dto.receta.RecetaSearchDto;
import com.ug.ec.dto.receta.RecetaUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IReceta;
import com.ug.ec.mapper.RecetaMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Importar la clase de configuración
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class RecetaService implements IReceta {
    @Autowired
    private RecetaDao recetaDao;

    @Autowired
    private PacienteDao pacienteDao;

    @Autowired
    private ExpedienteDiagnosticoDao expedienteDiagnosticoDao;

    @Autowired
    private RecetaMapper recetaMapper;

    @Autowired
    private RestTemplate restTemplate;  // Inyección de RestTemplate

    @Override
    public List<RecetaDto> getAll() {
        try {
            List<Receta> recetas = recetaDao.findAll();
            return recetaMapper.toDtos(recetas);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public RecetaSearchDto getById(Long id) {
        Receta receta = recetaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return recetaMapper.toSearchDto(receta);
    }

    @Override
    @Transactional
    public RecetaDto create(RecetaCreateDto dto) {
        Paciente paciente = pacienteDao.findById(dto.getPaciente())
                .orElseThrow(() -> new CustomRuntimeException(
                        "El paciente ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        ExpedienteDiagnostico expedienteDiagnostico = expedienteDiagnosticoDao.findById(
                dto.getExpedienteDiagnostico()
        ).orElseThrow(() -> new CustomRuntimeException(
                "El diagnostico de expediente ingresado no existe",
                HttpStatus.NOT_FOUND,
                "404"
        ));

        Receta receta = recetaMapper.toEntity(dto);
        receta.setExpedienteDiagnostico(expedienteDiagnostico);
        receta.setPaciente(paciente);

        Receta savedReceta = recetaDao.save(receta);
        return recetaMapper.toDto(savedReceta);
    }

    @Override
    @Transactional
    public RecetaDto update(RecetaUpdateDto dto) {
        Receta recetaSeach = recetaDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Receta beforeUpdate = new Receta();
        BeanUtils.copyProperties(recetaSeach, beforeUpdate);

        fieldsUpdate(recetaSeach, dto);

        if (!recetaSeach.equals(beforeUpdate)) {
            Receta recetaUpdate = recetaDao.save(recetaSeach);
            return recetaMapper.toDto(recetaUpdate);
        }

        return recetaMapper.toDto(recetaSeach);
    }

    @Override
    public void fieldsUpdate(Receta destino, RecetaUpdateDto origen) {
        Optional.ofNullable(origen.getPaciente()).ifPresent(id -> {
            destino.setPaciente(
                    pacienteDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El paciente ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });

        Optional.ofNullable(origen.getExpedienteDiagnostico()).ifPresent(id -> {
            destino.setExpedienteDiagnostico(
                    expedienteDiagnosticoDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El diagnostico de expediente ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });

        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
        Optional.ofNullable(origen.getObservaciones()).ifPresent(destino::setObservaciones);
        Optional.ofNullable(origen.getIndicaciones()).ifPresent(destino::setIndicaciones);
    }

    @Override
    public void delete(Long id) {
        Receta receta = recetaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        recetaDao.delete(receta);
    }

    // Nuevo método para obtener las recetas desde una API externa
    public List<RecetaDto> getRecetasFromApi() {
        try {
            String url = ApiUrlsConfig.API_RECETAS_URL;  // Acceder a la URL desde la configuración
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener las recetas desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
