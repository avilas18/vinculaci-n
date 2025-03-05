package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.usuario.*;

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
public class UsuarioService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(UsuarioService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.USUARIOS;
    }

    public List<UsuarioDTO> getAll() {
        ResponseEntity<UsuarioDTO[]> response = restTemplate.getForEntity(GET_URL(), UsuarioDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new UsuarioDTO[0]));
    }

    public UsuarioDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                UsuarioDTO.class,
                id
        );
    }



    public UsuarioDTO create(UsuarioSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), UsuarioDTO.class).getBody();
    }

    public UsuarioDTO update(UsuarioSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                UsuarioDTO.class
        ).getBody();
    }


}
