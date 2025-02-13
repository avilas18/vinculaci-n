package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.provincia.ProvinciaDto;
import com.ug.ec.pojos.provincia.ProvinciaNameDto;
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
public class ProvinciaService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(ProvinciaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PROVINCIAS;
    }

    public List<ProvinciaDto> getAll() {
        ResponseEntity<ProvinciaDto[]> response = restTemplate.getForEntity(GET_URL(), ProvinciaDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new ProvinciaDto[0]));
    }

    public ProvinciaNameDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                ProvinciaNameDto.class,
                id
        );
    }

    public ProvinciaDto create(ProvinciaDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), ProvinciaDto.class).getBody();
    }

    public ProvinciaDto update(ProvinciaDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                ProvinciaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
