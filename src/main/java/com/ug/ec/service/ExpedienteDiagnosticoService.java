package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.expedientediagnostico.*;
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
public class ExpedienteDiagnosticoService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(ExpedienteDiagnosticoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.EXPEDIENTE_DIAGNOSTICOS;
    }

    public List<ExpedienteDiagnosticoDTO> getAll() {
        ResponseEntity<ExpedienteDiagnosticoDTO[]> response = restTemplate.getForEntity(GET_URL(), ExpedienteDiagnosticoDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new ExpedienteDiagnosticoDTO[0]));
    }

    public ExpedienteDiagnosticoDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                ExpedienteDiagnosticoDTO.class,
                id
        );
    }

    public ExpedienteDiagnosticoDTO create(ExpedienteDiagnosticoSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), ExpedienteDiagnosticoDTO.class).getBody();
    }

    public ExpedienteDiagnosticoDTO update(ExpedienteDiagnosticoSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                ExpedienteDiagnosticoDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
