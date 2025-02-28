package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.autoidentificacion_etnica.IdentidadEtnicaDto;
import com.ug.ec.pojos.autoidentificacion_etnica.IdentidadEtnicaSearchDto;
import com.ug.ec.pojos.autoidentificacion_etnica.IdentidadEtnicaCreateDto;
import com.ug.ec.pojos.autoidentificacion_etnica.IdentidadEtnicaUpdateDto;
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
public class AutoidentificacionEtnicaService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(AutoidentificacionEtnicaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.AUTOIDENTIFICACION_ETNICA;
    }

    public List<IdentidadEtnicaDto> getAll() {
        ResponseEntity<IdentidadEtnicaDto[]> response = restTemplate.getForEntity(GET_URL(), IdentidadEtnicaDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new IdentidadEtnicaDto[0]));
    }

    public IdentidadEtnicaSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                IdentidadEtnicaSearchDto.class,
                id
        );
    }

    public IdentidadEtnicaDto create(IdentidadEtnicaCreateDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), IdentidadEtnicaDto.class).getBody();
    }

    public IdentidadEtnicaDto update(IdentidadEtnicaUpdateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                IdentidadEtnicaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
