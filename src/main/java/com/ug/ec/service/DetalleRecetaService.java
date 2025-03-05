package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.detallereceta.*;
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
public class DetalleRecetaService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(DetalleRecetaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.DETALLE_RECETA;
    }

    public List<DetalleRecetaDTO> getAll() {
        ResponseEntity<DetalleRecetaDTO[]> response = restTemplate.getForEntity(GET_URL(), DetalleRecetaDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new DetalleRecetaDTO[0]));
    }

    public DetalleRecetaDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                DetalleRecetaDTO.class,
                id
        );
    }

    public DetalleRecetaDTO create(DetalleRecetaSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), DetalleRecetaDTO.class).getBody();
    }

    public DetalleRecetaDTO update(DetalleRecetaSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                DetalleRecetaDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
