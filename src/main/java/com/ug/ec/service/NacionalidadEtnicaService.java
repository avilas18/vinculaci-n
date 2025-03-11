package com.ug.ec.service;

import com.ug.ec.pojos.nacionalidadetnica.*;

import com.ug.ec.config.ApiRoutes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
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
public class NacionalidadEtnicaService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(NacionalidadEtnicaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.NACIONALIDADES_ETNICAS;
    }

    public List<NacionalidadEtnicaDTO> getAll() {
        ResponseEntity<NacionalidadEtnicaDTO[]> response = restTemplate.getForEntity(GET_URL(), NacionalidadEtnicaDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new NacionalidadEtnicaDTO[0]));
    }

    public NacionalidadEtnicaDTO getById(Long id) {
        return restTemplate.getForObject(GET_URL() + "/{id}", NacionalidadEtnicaDTO.class, id);
    }

    public NacionalidadEtnicaDTO create(NacionalidadEtnicaSaveDTO dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(dto),
                NacionalidadEtnicaDTO.class
        ).getBody();
    }

    public NacionalidadEtnicaDTO update(NacionalidadEtnicaSaveDTO dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                NacionalidadEtnicaDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
