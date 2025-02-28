package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.detalle_receta.DetalleRecetaDto;
import com.ug.ec.pojos.detalle_receta.DetalleRecetaSearchDto;
import com.ug.ec.pojos.detalle_receta.DetalleRecetaCreateDto;
import com.ug.ec.pojos.detalle_receta.DetalleRecetaUpdateDto;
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

    public List<DetalleRecetaDto> getAll() {
        ResponseEntity<DetalleRecetaDto[]> response = restTemplate.getForEntity(GET_URL(), DetalleRecetaDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new DetalleRecetaDto[0]));
    }

    public DetalleRecetaSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                DetalleRecetaSearchDto.class,
                id
        );
    }

    public DetalleRecetaDto create(DetalleRecetaCreateDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), DetalleRecetaDto.class).getBody();
    }

    public DetalleRecetaDto update(DetalleRecetaUpdateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                DetalleRecetaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
