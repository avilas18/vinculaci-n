package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.registro_admision.RegistroAdmisionCreateDto;
import com.ug.ec.pojos.registro_admision.RegistroAdmisionDto;
import com.ug.ec.pojos.registro_admision.RegistroAdmisionSearchDto;
import com.ug.ec.pojos.registro_admision.RegistroAdmisionUpdateDto;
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
public class RegistroAdmisionService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(RegistroAdmisionService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.REGISTRO_ADMISIONES;
    }

    public List<RegistroAdmisionDto> getAll() {
        ResponseEntity<RegistroAdmisionDto[]> response = restTemplate.getForEntity(GET_URL(), RegistroAdmisionDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new RegistroAdmisionDto[0]));
    }

    public RegistroAdmisionSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                RegistroAdmisionSearchDto.class,
                id
        );
    }

    public RegistroAdmisionDto create(RegistroAdmisionCreateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(pojo),
                RegistroAdmisionDto.class
        ).getBody();
    }

    public RegistroAdmisionDto update(RegistroAdmisionUpdateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                RegistroAdmisionDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
