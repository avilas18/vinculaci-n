package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.catalogo.*;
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

    public List<CatalogoDTO> getAll() {
        ResponseEntity<CatalogoDTO[]> response = restTemplate.getForEntity(GET_URL(), CatalogoDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new CatalogoDTO[0]));
    }

    public CatalogoDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                CatalogoDTO.class,
                id
        );
    }


    public CatalogoDTO create(CatalogoSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), CatalogoDTO.class).getBody();
    }

    public CatalogoDTO update(CatalogoSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                CatalogoDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}

