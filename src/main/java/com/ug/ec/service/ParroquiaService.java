package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.parroquia.ParroquiaCreateDto;
import com.ug.ec.pojos.parroquia.ParroquiaDto;
import com.ug.ec.pojos.parroquia.ParroquiaSearchDto;
import com.ug.ec.pojos.parroquia.ParroquiaUpdateDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class ParroquiaService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(ParroquiaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PARROQUIAS;
    }

    public List<ParroquiaDto> getAll() {
        ResponseEntity<ParroquiaDto[]> response = restTemplate.getForEntity(GET_URL(), ParroquiaDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new ParroquiaDto[0]));
    }

    public ParroquiaSearchDto getById(Long id) {
        return restTemplate.getForObject(GET_URL() + "/{id}", ParroquiaSearchDto.class, id);
    }

    public ParroquiaDto create(ParroquiaCreateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(dto),
                ParroquiaDto.class
        ).getBody();
    }

    public ParroquiaDto update(ParroquiaUpdateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                ParroquiaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

