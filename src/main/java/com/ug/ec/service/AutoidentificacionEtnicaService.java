package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.autoidetnica.*;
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

    public List<AutoIdentidadEtnicaDTO> getAll() {
        ResponseEntity<AutoIdentidadEtnicaDTO[]> response = restTemplate.getForEntity(GET_URL(), AutoIdentidadEtnicaDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new AutoIdentidadEtnicaDTO[0]));
    }

    public AutoIdentidadEtnicaDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                AutoIdentidadEtnicaDTO.class,
                id
        );
    }

    public AutoIdentidadEtnicaDTO create(AutoIdentidadEtnicaSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), AutoIdentidadEtnicaDTO.class).getBody();
    }

    public AutoIdentidadEtnicaDTO update(AutoIdentidadEtnicaSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                AutoIdentidadEtnicaDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
