package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.permiso.PermisoDto;
import com.ug.ec.pojos.rol.RolDto;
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
public class RolService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(RolService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.ROLES;
    }

    public List<RolDto> getAll() {
        ResponseEntity<RolDto[]> response = restTemplate.getForEntity(GET_URL(), RolDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new RolDto[0]));
    }

    public RolDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                RolDto.class,
                id
        );
    }

    public RolDto create(RolDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(pojo),
                RolDto.class
        ).getBody();
    }

    public RolDto update(RolDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                RolDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
