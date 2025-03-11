package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.permiso.*;
import com.ug.ec.pojos.rol.*;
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

    public List<RolDTO> getAll() {
        ResponseEntity<RolDTO[]> response = restTemplate.getForEntity(GET_URL(), RolDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new RolDTO[0]));
    }

    public RolDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                RolDTO.class,
                id
        );
    }

    public RolDTO create(RolSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(pojo),
                RolDTO.class
        ).getBody();
    }

    public RolDTO update(RolSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                RolDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }
}
