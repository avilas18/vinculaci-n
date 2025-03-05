package com.ug.ec.service;

import com.ug.ec.pojos.paciente.*;
import com.ug.ec.config.ApiRoutes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class PacienteService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(PacienteService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PACIENTES;
    }

    public List<PacienteDTO> getAll() {
        ResponseEntity<PacienteDTO[]> response = restTemplate.getForEntity(GET_URL(), PacienteDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PacienteDTO[0]));
    }

    public PacienteDTO getById(Long id) {
        return restTemplate.getForObject(GET_URL() + "/{id}", PacienteDTO.class, id);
    }

    public PacienteDTO create(PacienteSaveDTO dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(dto),
                PacienteDTO.class
        ).getBody();
    }

    public PacienteDTO update(PacienteSaveDTO dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                PacienteDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

