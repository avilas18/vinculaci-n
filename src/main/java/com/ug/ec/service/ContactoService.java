package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.contacto.ContactoDto;
import com.ug.ec.pojos.contacto.ContactoSearchDto;
import com.ug.ec.pojos.contacto.ContactoCreateDto;
import com.ug.ec.pojos.contacto.ContactoUpdateDto;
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

    public List<ContactoDto> getAll() {
        ResponseEntity<ContactoDto[]> response = restTemplate.getForEntity(GET_URL(), ContactoDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new ContactoDto[0]));
    }

    public ContactoSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                ContactoSearchDto.class,
                id
        );
    }

    public ContactoDto create(ContactoCreateDto pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), ContactoDto.class).getBody();
    }

    public ContactoDto update(ContactoUpdateDto pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                ContactoDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

