package com.ug.ec.service;

import com.ug.ec.config.ApiUrlsConfig;
import com.ug.ec.pojos.agendamiento_cita.AgendamientoCitaCreateDto;
import com.ug.ec.pojos.agendamiento_cita.AgendamientoCitaDto;
import com.ug.ec.pojos.agendamiento_cita.AgendamientoCitaSearchDto;
import com.ug.ec.pojos.agendamiento_cita.AgendamientoCitaUpdateDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class AgendamientoCitaService {

    @Autowired
    private RestTemplate restTemplate;


    public List<AgendamientoCitaDto> getAll() {
        ResponseEntity<AgendamientoCitaDto[]> response = restTemplate.getForEntity(
                "getURI()",
                AgendamientoCitaDto[].class
        );

        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public AgendamientoCitaSearchDto getById(Long id) {
        return restTemplate.getForObject(
                "getURI()" + "/{id}",
                AgendamientoCitaSearchDto.class,
                id
        );
    }

    public AgendamientoCitaDto create(AgendamientoCitaCreateDto pojo) {
        return restTemplate.postForObject("getURI()", pojo, AgendamientoCitaDto.class);
    }

    public AgendamientoCitaDto update(AgendamientoCitaUpdateDto pojo) {
        return restTemplate.exchange(
                "getURI()",
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                AgendamientoCitaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete("getURI()" + "/" + id); // Realiza la solicitud DELETE
    }
}
