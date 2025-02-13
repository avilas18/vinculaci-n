package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.pojos.expediente_diagnostico.ExpedienteDiagnosticoSearchDto;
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

    public List<ExpedienteDiagnosticoDto> getAll() {
        ResponseEntity<ExpedienteDiagnosticoDto[]> response = restTemplate.getForEntity(GET_URL(), ExpedienteDiagnosticoDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new ExpedienteDiagnosticoDto[0]));
    }

    public ExpedienteDiagnosticoSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                ExpedienteDiagnosticoSearchDto.class,
                id
        );
    }

    public ExpedienteDiagnosticoDto create(ExpedienteDiagnosticoDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), ExpedienteDiagnosticoDto.class).getBody();
    }

    public ExpedienteDiagnosticoDto update(ExpedienteDiagnosticoDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                ExpedienteDiagnosticoDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
