package com.ug.ec.service;

import com.ug.ec.pojos.medico.MedicoDto;
import com.ug.ec.pojos.medico.MedicoSearchDto;
import com.ug.ec.pojos.medico.MedicoCreateDto;
import com.ug.ec.pojos.medico.MedicoUpdateDto;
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
public class MedicoService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(MedicoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.MEDICOS;
    }

    public List<MedicoDto> getAll() {
        ResponseEntity<MedicoDto[]> response = restTemplate.getForEntity(GET_URL(), MedicoDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new MedicoDto[0]));
    }

    public MedicoSearchDto getById(Long id) {
        return restTemplate.getForObject(GET_URL() + "/{id}", MedicoSearchDto.class, id);
    }

    public MedicoDto create(MedicoCreateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(dto),
                MedicoDto.class
        ).getBody();
    }

    public MedicoDto update(MedicoUpdateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                MedicoDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

