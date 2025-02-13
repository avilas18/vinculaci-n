package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.pueblo.PuebloDto;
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
public class PuebloService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(PuebloService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PUEBLOS;
    }

    public List<PuebloDto> getAll() {
        ResponseEntity<PuebloDto[]> response = restTemplate.getForEntity(GET_URL(), PuebloDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PuebloDto[0]));
    }

    public PuebloDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                PuebloDto.class,
                id
        );
    }

    public PuebloDto create(PuebloDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), PuebloDto.class).getBody();
    }

    public PuebloDto update(PuebloDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                PuebloDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
