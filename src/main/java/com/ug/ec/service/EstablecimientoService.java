package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.establecimiento.EstablecimientoDto;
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
public class EstablecimientoService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(EstablecimientoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.ESTABLECIMIENTOS;
    }

    public List<EstablecimientoDto> getAll() {
        ResponseEntity<EstablecimientoDto[]> response = restTemplate.getForEntity(GET_URL(), EstablecimientoDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new EstablecimientoDto[0]));
    }

    public EstablecimientoDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                EstablecimientoDto.class,
                id
        );
    }


    public EstablecimientoDto create(EstablecimientoDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), EstablecimientoDto.class).getBody();
    }

    public EstablecimientoDto update(EstablecimientoDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                EstablecimientoDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}