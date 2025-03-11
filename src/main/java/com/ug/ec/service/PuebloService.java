package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.pueblo.*;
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
public class PuebloService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(PuebloService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PUEBLOS;
    }

    public List<PuebloDTO> getAll() {
        ResponseEntity<PuebloDTO[]> response = restTemplate.getForEntity(GET_URL(), PuebloDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PuebloDTO[0]));
    }

    public PuebloDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                PuebloDTO.class,
                id
        );
    }

    public PuebloDTO create(PuebloSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), PuebloDTO.class).getBody();
    }

    public PuebloDTO update(PuebloSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                PuebloDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
