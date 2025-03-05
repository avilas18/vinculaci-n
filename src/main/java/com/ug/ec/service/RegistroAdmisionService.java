package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.registroadmision.*;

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
public class RegistroAdmisionService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(RegistroAdmisionService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.REGISTRO_ADMISIONES;
    }

    public List<RegistroAdmisionDTO> getAll() {
        ResponseEntity<RegistroAdmisionDTO[]> response = restTemplate.getForEntity(GET_URL(), RegistroAdmisionDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new RegistroAdmisionDTO[0]));
    }

    public RegistroAdmisionDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                RegistroAdmisionDTO.class,
                id
        );
    }

    public RegistroAdmisionDTO create(RegistroAdmisionSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(pojo),
                RegistroAdmisionDTO.class
        ).getBody();
    }

    public RegistroAdmisionDTO update(RegistroAdmisionSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                RegistroAdmisionDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
