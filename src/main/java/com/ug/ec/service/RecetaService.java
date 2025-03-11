package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.receta.*;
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
public class RecetaService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(RecetaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.RECETAS;
    }

    public List<RecetaDTO> getAll() {
        ResponseEntity<RecetaDTO[]> response = restTemplate.getForEntity(GET_URL(), RecetaDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new RecetaDTO[0]));
    }

    public RecetaDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                RecetaDTO.class,
                id
        );
    }

    public RecetaDTO create(RecetaSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), RecetaDTO.class).getBody();
    }

    public RecetaDTO update(RecetaSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                RecetaDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
