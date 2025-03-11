package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.agendamientocita.*;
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
public class AgendamientoCitaService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.AGENDA_CITA_MEDICAS;
    }

    public List<AgendaCitaDTO> getAll() {
        ResponseEntity<AgendaCitaDTO[]> response = restTemplate.getForEntity(
                GET_URL(),
                AgendaCitaDTO[].class
        );

        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public AgendaCitaDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                AgendaCitaDTO.class,
                id
        );
    }

    public AgendaCitaDTO create(AgendaCitaSaveDTO pojo) {
        return restTemplate.postForObject(GET_URL(), pojo, AgendaCitaDTO.class);
    }

    public AgendaCitaDTO update(AgendaCitaSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                AgendaCitaDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
