package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.permiso.PermisoDto;
import com.ug.ec.pojos.permiso.PermisoNameDto;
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
public class PermisoService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(PermisoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PERMISOS;
    }

    public List<PermisoDto> getAll() {
        ResponseEntity<PermisoDto[]> response = restTemplate.getForEntity(GET_URL(), PermisoDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PermisoDto[0]));
    }

    public PermisoDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                PermisoDto.class,
                id
        );
    }

    public PermisoDto create(PermisoDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), PermisoDto.class).getBody();
    }

    public PermisoDto update(PermisoDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                PermisoDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }

    // Método adicional para obtener permisos por nombre
    public List<PermisoNameDto> getByName(String name) {
        ResponseEntity<PermisoNameDto[]> response = restTemplate.getForEntity(GET_URL() + "/name/{name}", PermisoNameDto[].class, name);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PermisoNameDto[0]));
    }
}
