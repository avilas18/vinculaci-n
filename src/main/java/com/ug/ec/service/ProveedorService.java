package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.proveedor.ProveedorDto;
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
public class ProveedorService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(ProveedorService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PROVEEDORES;
    }

    public List<ProveedorDto> getAll() {
        ResponseEntity<ProveedorDto[]> response = restTemplate.getForEntity(GET_URL(), ProveedorDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new ProveedorDto[0]));
    }

    public ProveedorDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                ProveedorDto.class,
                id
        );
    }

    public ProveedorDto create(ProveedorDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), ProveedorDto.class).getBody();
    }

    public ProveedorDto update(ProveedorDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                ProveedorDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
