package com.ug.ec.service;

import com.ug.ec.pojos.medico.*;

import com.ug.ec.config.ApiRoutes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class MedicoService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(MedicoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.MEDICOS;
    }

    public List<MedicoDTO> getAll() {
        ResponseEntity<MedicoDTO[]> response = restTemplate.getForEntity(GET_URL(), MedicoDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new MedicoDTO[0]));
    }

    public MedicoDTO getById(Long id) {
        return restTemplate.getForObject(GET_URL() + "/{id}", MedicoDTO.class, id);
    }

    public MedicoDTO create(MedicoSaveDTO dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(dto),
                MedicoDTO.class
        ).getBody();
    }

    public MedicoDTO update(MedicoSaveDTO dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                MedicoDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

