package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.detallecatalogo.*;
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
public class DetalleCatalogoService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(DetalleCatalogoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.DETALLE_CATALOGO;
    }

    public List<DetalleCatalogoDTO> getAll() {
        ResponseEntity<DetalleCatalogoDTO[]> response = restTemplate.getForEntity(GET_URL(), DetalleCatalogoDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new DetalleCatalogoDTO[0]));
    }

    public DetalleCatalogoDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                DetalleCatalogoDTO.class,
                id
        );
    }

    public DetalleCatalogoDTO create(DetalleCatalogoSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), DetalleCatalogoDTO.class).getBody();
    }

    public DetalleCatalogoDTO update(DetalleCatalogoSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                DetalleCatalogoDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
