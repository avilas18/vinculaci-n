package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.receta.RecetaCreateDto;
import com.ug.ec.pojos.receta.RecetaDto;
import com.ug.ec.pojos.receta.RecetaSearchDto;
import com.ug.ec.pojos.receta.RecetaUpdateDto;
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

    public List<RecetaDto> getAll() {
        ResponseEntity<RecetaDto[]> response = restTemplate.getForEntity(GET_URL(), RecetaDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new RecetaDto[0]));
    }

    public RecetaSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                RecetaSearchDto.class,
                id
        );
    }

    public RecetaDto create(RecetaCreateDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), RecetaDto.class).getBody();
    }

    public RecetaDto update(RecetaUpdateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                RecetaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
