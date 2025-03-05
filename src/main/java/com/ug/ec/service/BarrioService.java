package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.barrio.*;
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
public class BarrioService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(BarrioService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.BARRIOS;
    }

    public List<BarrioDTO> getAll() {
        ResponseEntity<BarrioDTO[]> response = restTemplate.getForEntity(GET_URL(), BarrioDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new BarrioDTO[0]));
    }

    public BarrioDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                BarrioDTO.class,
                id
        );
    }

    public BarrioDTO create(BarrioSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), BarrioDTO.class).getBody();
    }

    public BarrioDTO update(BarrioSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                BarrioDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
