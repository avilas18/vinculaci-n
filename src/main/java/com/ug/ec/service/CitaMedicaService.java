package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.cita_medica.CitaMedicaDto;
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
public class CitaMedicaService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(CitaMedicaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.CITAS_MEDICAS;
    }

    public List<CitaMedicaDto> getAll() {
        ResponseEntity<CitaMedicaDto[]> response = restTemplate.getForEntity(GET_URL(), CitaMedicaDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new CitaMedicaDto[0]));
    }

    public CitaMedicaDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                CitaMedicaDto.class,
                id
        );
    }

    public CitaMedicaDto create(CitaMedicaDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), CitaMedicaDto.class).getBody();
    }

    public CitaMedicaDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                CitaMedicaDto.class,
                id
        );
    }

    public CitaMedicaDto update(CitaMedicaDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                CitaMedicaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
