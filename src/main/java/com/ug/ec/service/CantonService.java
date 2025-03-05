package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.canton.*;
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
public class CantonService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(CantonService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.CANTONES;
    }

    public List<CantonDTO> getAll() {
        ResponseEntity<CantonDTO[]> response = restTemplate.getForEntity(GET_URL(), CantonDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new CantonDTO[0]));
    }

    public CantonDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                CantonDTO.class,
                id
        );
    }

    public CantonDTO create(CantonSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), CantonDTO.class).getBody();
    }

    public CantonDTO update(CantonSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                CantonDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
