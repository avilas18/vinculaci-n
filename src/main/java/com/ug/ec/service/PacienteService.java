package com.ug.ec.service;

import com.ug.ec.pojos.paciente.PacienteDto;
import com.ug.ec.pojos.paciente.PacienteCreateDto;
import com.ug.ec.pojos.paciente.PacienteSearchDto;
import com.ug.ec.pojos.paciente.PacienteUpdateDto;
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

    public List<PacienteDto> getAll() {
        ResponseEntity<PacienteDto[]> response = restTemplate.getForEntity(GET_URL(), PacienteDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PacienteDto[0]));
    }

    public PacienteSearchDto getById(Long id) {
        return restTemplate.getForObject(GET_URL() + "/{id}", PacienteSearchDto.class, id);
    }

    public PacienteDto create(PacienteCreateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(dto),
                PacienteDto.class
        ).getBody();
    }

    public PacienteDto update(PacienteUpdateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                PacienteDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

