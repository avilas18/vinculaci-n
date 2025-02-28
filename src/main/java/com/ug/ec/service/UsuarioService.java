package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.usuario.UsuarioDto;
import com.ug.ec.pojos.usuario.UsuarioSearchDto;
import com.ug.ec.pojos.usuario.UsuarioCreateDto;
import com.ug.ec.pojos.usuario.UsuarioUpdateDto;
import com.ug.ec.pojos.usuario.UsuarioNameDto;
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

    public List<UsuarioDto> getAll() {
        ResponseEntity<UsuarioDto[]> response = restTemplate.getForEntity(GET_URL(), UsuarioDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new UsuarioDto[0]));
    }

    public UsuarioSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                UsuarioSearchDto.class,
                id
        );
    }

    public UsuarioDto getByUsername(String username) {
        return restTemplate.getForObject(
                GET_URL() + "/username/{username}",
                UsuarioDto.class,
                username
        );
    }

    public UsuarioDto create(UsuarioCreateDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), UsuarioDto.class).getBody();
    }

    public UsuarioDto update(UsuarioUpdateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                UsuarioDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }

    public UsuarioNameDto getUsername(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}/username",
                UsuarioNameDto.class,
                id
        );
    }
}
