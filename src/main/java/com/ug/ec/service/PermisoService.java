package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.permiso.*;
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

    public List<PermisoDTO> getAll() {
        ResponseEntity<PermisoDTO[]> response = restTemplate.getForEntity(GET_URL(), PermisoDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PermisoDTO[0]));
    }

    public PermisoDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                PermisoDTO.class,
                id
        );
    }

    public PermisoDTO create(PermisoSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), PermisoDTO.class).getBody();
    }

    public PermisoDTO update(PermisoSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                PermisoDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }

    // Metodo adicional para obtener permisos por nombre
    public List<PermisoDTO> getByName(String name) {
        ResponseEntity<PermisoDTO[]> response = restTemplate.getForEntity(GET_URL() + "/name/{name}", PermisoDTO[].class, name);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PermisoDTO[0]));
    }
}
