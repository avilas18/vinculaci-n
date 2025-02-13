package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.persona.PersonaDto;
import com.ug.ec.pojos.persona.PersonaSearchDto;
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

    public List<PersonaDto> getAll() {
        ResponseEntity<PersonaDto[]> response = restTemplate.getForEntity(
                GET_URL(),
                PersonaDto[].class
        );

        logger.info(response.toString());

        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public PersonaSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                PersonaSearchDto.class,
                id
        );
    }

    public PersonaDto create(PersonaDto pojo) {
        return restTemplate.postForObject(apiBaseUrl, pojo, PersonaDto.class);
    }

    public PersonaDto update(PersonaDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                PersonaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
