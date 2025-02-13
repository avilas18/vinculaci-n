package com.ug.ec.service;

import com.ug.ec.pojos.nacionalidad_etnica.NacionalidadEtnicaDto;
import com.ug.ec.pojos.nacionalidad_etnica.NacionalidadEtnicaSearchDto;
import com.ug.ec.pojos.nacionalidad_etnica.NacionalidadEtnicaCreateDto;
import com.ug.ec.pojos.nacionalidad_etnica.NacionalidadEtnicaUpdateDto;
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

    public List<NacionalidadEtnicaDto> getAll() {
        ResponseEntity<NacionalidadEtnicaDto[]> response = restTemplate.getForEntity(GET_URL(), NacionalidadEtnicaDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new NacionalidadEtnicaDto[0]));
    }

    public NacionalidadEtnicaSearchDto getById(Long id) {
        return restTemplate.getForObject(GET_URL() + "/{id}", NacionalidadEtnicaSearchDto.class, id);
    }

    public NacionalidadEtnicaDto create(NacionalidadEtnicaCreateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.POST,
                new HttpEntity<>(dto),
                NacionalidadEtnicaDto.class
        ).getBody();
    }

    public NacionalidadEtnicaDto update(NacionalidadEtnicaUpdateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                NacionalidadEtnicaDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}
