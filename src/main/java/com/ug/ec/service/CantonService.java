package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.canton.CantonCreateDto;
import com.ug.ec.pojos.canton.CantonDto;
import com.ug.ec.pojos.canton.CantonUpdateDto;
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

    public List<CantonDto> getAll() {
        ResponseEntity<CantonDto[]> response = restTemplate.getForEntity(GET_URL(), CantonDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new CantonDto[0]));
    }

    public CantonDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                CantonDto.class,
                id
        );
    }

    public CantonDto create(CantonCreateDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), CantonDto.class).getBody();
    }

    public CantonDto update(CantonUpdateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                CantonDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
