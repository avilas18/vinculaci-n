package com.ug.ec.service;

import com.ug.ec.dao.AgendamientoCitaDao;
import com.ug.ec.dao.CitaMedicaDao;
import com.ug.ec.dao.MedicoDao;
import com.ug.ec.dao.PacienteDao;
import com.ug.ec.domain.AgendamientoCita;
import com.ug.ec.domain.CitaMedica;
import com.ug.ec.domain.Medico;
import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaCreateDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaSearchDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IAgendamientoCita;
import com.ug.ec.mapper.AgendamientoCitaMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Asegúrate de importar ApiUrlsConfig
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class AgendamientoCitaService implements IAgendamientoCita {
    @Autowired
    private AgendamientoCitaDao agendamientoCitaDao;

    @Autowired
    private CitaMedicaDao citaMedicaDao;

    @Autowired
    private MedicoDao medicoDao;

    @Autowired
    private PacienteDao pacienteDao;

    @Autowired
    private AgendamientoCitaMapper citaMapper;

    @Autowired
    private RestTemplate restTemplate;  // Asegúrate de que RestTemplate está inyectado

    @Override
    public List<AgendamientoCitaDto> getAll() {
        try {
            List<AgendamientoCita> agendamientoCitas = agendamientoCitaDao.findAll();
            return citaMapper.toDtos(agendamientoCitas);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public AgendamientoCitaSearchDto getById(Long id) {
        AgendamientoCita agendamientoCita = agendamientoCitaDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return citaMapper.toSearchDto(agendamientoCita);
    }

    @Override
    @Transactional
    public AgendamientoCitaDto create(AgendamientoCitaCreateDto dto) {
        CitaMedica citaMedica = citaMedicaDao.findById(dto.getCitaMedica())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "La cita medica ingresada no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Medico medico = medicoDao.findById(dto.getMedico())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "El medico ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Paciente paciente = pacienteDao.findById(dto.getPaciente())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "El paciente ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        // Validación de duplicados
        boolean existe = agendamientoCitaDao.existsByCitaMedicaAndMedicoAndPaciente(
                citaMedica,
                medico,
                paciente
        );
        if (existe) {
            throw new CustomRuntimeException(
                    "Ya existe un agendamiento para esta cita, médico y paciente.",
                    HttpStatus.CONFLICT,
                    "409"
            );
        }

        AgendamientoCita agendamientoCita = citaMapper.toEntity(dto);

        agendamientoCita.setCitaMedica(citaMedica);
        agendamientoCita.setMedico(medico);
        agendamientoCita.setPaciente(paciente);

        AgendamientoCita newAgendamientoCita = agendamientoCitaDao.save(agendamientoCita);
        return citaMapper.toDto(newAgendamientoCita);
    }

    @Override
    @Transactional
    public AgendamientoCitaDto update(AgendamientoCitaUpdateDto dto) {
        AgendamientoCita agendamientoCitaSearch = agendamientoCitaDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        AgendamientoCita beforeUpdate = new AgendamientoCita();
        BeanUtils.copyProperties(agendamientoCitaSearch, beforeUpdate);

        fieldsUpdate(agendamientoCitaSearch, dto);

        // Verificamos si hubo cambios antes de guardar
        if (!agendamientoCitaSearch.equals(beforeUpdate)) {
            AgendamientoCita agendamientoCitaUpdate = agendamientoCitaDao.save(agendamientoCitaSearch);
            return citaMapper.toDto(agendamientoCitaUpdate);
        }

        return citaMapper.toDto(agendamientoCitaSearch);
    }

    @Override
    public void fieldsUpdate(AgendamientoCita destino, AgendamientoCitaUpdateDto origen) {
        Optional.ofNullable(origen.getFechaCita()).ifPresent(destino::setFechaCita);
        Optional.ofNullable(origen.getHora()).ifPresent(destino::setHora);
        Optional.ofNullable(origen.getFechaAgendamiento()).ifPresent(destino::setFechaAgendamiento);
        Optional.ofNullable(origen.getCitaMedica()).ifPresent(id -> {
                    destino.setCitaMedica(
                            citaMedicaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                            "La cita medica ingresada no existe",
                                            HttpStatus.NOT_FOUND,
                                            "404"
                                    )
                            )
                    );
                }
        );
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
        AgendamientoCita agendamientoCita = agendamientoCitaDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        agendamientoCitaDao.delete(agendamientoCita);
    }

    // Método adicional para llamar a la API externa usando RestTemplate
    public List<AgendamientoCitaDto> getAgendamientosFromApi() {
        try {
            String url = ApiUrlsConfig.API_AGENDACITAMEDICA_URL;  // Usa la URL definida en ApiUrlsConfig
            return restTemplate.getForObject(url, List.class);  // Realiza la solicitud GET
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los agendamientos de la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
