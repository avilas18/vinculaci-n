package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.empleado.EmpleadoDto;
import com.ug.ec.pojos.empleado.EmpleadoSearchDto;
import com.ug.ec.pojos.empleado.EmpleadoCreateDto;
import com.ug.ec.pojos.empleado.EmpleadoUpdateDto;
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

    public List<EmpleadoDto> getAll() {
        ResponseEntity<EmpleadoDto[]> response = restTemplate.getForEntity(GET_URL(), EmpleadoDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new EmpleadoDto[0]));
    }

    public EmpleadoSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                EmpleadoSearchDto.class,
                id
        );
    }

    public EmpleadoDto create(EmpleadoCreateDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), EmpleadoDto.class).getBody();
    }

    public EmpleadoDto update(EmpleadoUpdateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                EmpleadoDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
