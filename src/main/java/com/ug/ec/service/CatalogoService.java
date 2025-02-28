package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.catalogo.CatalogoDto;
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
public class CatalogoService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(CatalogoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.CATALOGOS;
    }

    public List<CatalogoDto> getAll() {
        ResponseEntity<CatalogoDto[]> response = restTemplate.getForEntity(GET_URL(), CatalogoDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new CatalogoDto[0]));
    }

    public CatalogoDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                CatalogoDto.class,
                id
        );
    }


    public CatalogoDto create(CatalogoDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), CatalogoDto.class).getBody();
    }

    public CatalogoDto update(CatalogoDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                CatalogoDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}

