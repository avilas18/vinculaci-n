package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.contacto.*;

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
public class ContactoService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(ContactoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.CONTACTO;
    }

    public List<ContactoDTO> getAll() {
        ResponseEntity<ContactoDTO[]> response = restTemplate.getForEntity(GET_URL(), ContactoDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new ContactoDTO[0]));
    }

    public ContactoDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                ContactoDTO.class,
                id
        );
    }

    public ContactoDTO create(ContactoSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), ContactoDTO.class).getBody();
    }

    public ContactoDTO update(ContactoSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                ContactoDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

