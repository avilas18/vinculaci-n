package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.empleado.*;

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
public class EmpleadoService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(EmpleadoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.EMPLEADOS;
    }

    public List<EmpleadoDTO> getAll() {
        ResponseEntity<EmpleadoDTO[]> response = restTemplate.getForEntity(GET_URL(), EmpleadoDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new EmpleadoDTO[0]));
    }

    public EmpleadoDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                EmpleadoDTO.class,
                id
        );
    }

    public EmpleadoDTO create(EmpleadoSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), EmpleadoDTO.class).getBody();
    }

    public EmpleadoDTO update(EmpleadoSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                EmpleadoDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
