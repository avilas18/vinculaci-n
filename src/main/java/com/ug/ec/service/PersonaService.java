package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.persona.*;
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
public class PersonaService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(PersonaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PERSONAS;
    }

    public List<PersonaDTO> getAll() {
        ResponseEntity<PersonaDTO[]> response = restTemplate.getForEntity(GET_URL(), PersonaDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PersonaDTO[0]));
    }



    public PersonaDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                PersonaDTO.class,
                id
        );
    }

    public PersonaDTO getByCedula(String cedula) {
        return restTemplate.getForObject(
                GET_URL() + "/cedula/{cedula}",
                PersonaDTO.class,
                cedula
        );
    }



    public PersonaDTO create(PersonaSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), PersonaDTO.class).getBody();
    }

    public PersonaDTO update(PersonaSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                PersonaDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
