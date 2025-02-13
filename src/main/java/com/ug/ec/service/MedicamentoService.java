package com.ug.ec.service;

import com.ug.ec.pojos.medicamento.MedicamentoDto;
import com.ug.ec.pojos.medicamento.MedicamentoSearchDto;
import com.ug.ec.pojos.medicamento.MedicamentoCreateDto;
import com.ug.ec.pojos.medicamento.MedicamentoUpdateDto;
import com.ug.ec.config.ApiRoutes;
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
public class MedicamentoService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(MedicamentoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.MEDICAMENTOS;
    }

    public List<MedicamentoDto> getAll() {
        ResponseEntity<MedicamentoDto[]> response = restTemplate.getForEntity(GET_URL(), MedicamentoDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new MedicamentoDto[0]));
    }

    public MedicamentoSearchDto getById(Long id) {
        return restTemplate.getForObject(GET_URL() + "/{id}", MedicamentoSearchDto.class, id);
    }

    public MedicamentoDto create(MedicamentoCreateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(dto),
                MedicamentoDto.class
        ).getBody();
    }

    public MedicamentoDto update(MedicamentoUpdateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                MedicamentoDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

