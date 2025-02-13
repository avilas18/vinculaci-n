package com.ug.ec.service;

import com.ug.ec.pojos.medicamento_stock.MedicamentoStockDto;
import com.ug.ec.pojos.medicamento_stock.MedicamentoStockSearchDto;
import com.ug.ec.pojos.medicamento_stock.MedicamentoStockCreateDto;
import com.ug.ec.pojos.medicamento_stock.MedicamentoStockUpdateDto;
import com.ug.ec.config.ApiRoutes;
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
public class MedicamentoStockService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(MedicamentoStockService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.MEDICAMENTOS_STOCK;
    }

    public List<MedicamentoStockDto> getAll() {
        ResponseEntity<MedicamentoStockDto[]> response = restTemplate.getForEntity(GET_URL(), MedicamentoStockDto[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new MedicamentoStockDto[0]));
    }

    public MedicamentoStockSearchDto getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                MedicamentoStockSearchDto.class,
                id
        );
    }

    public MedicamentoStockDto create(MedicamentoStockCreateDto dto) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(dto), MedicamentoStockDto.class).getBody();
    }

    public MedicamentoStockDto update(MedicamentoStockUpdateDto dto) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                MedicamentoStockDto.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id); // Realiza la solicitud DELETE
    }
}

