package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.parroquia.*;
import com.ug.ec.service.api.ApiService;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class ParroquiaService implements ApiService {
    @Autowired
    private HttpSession session;

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(ParroquiaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PARROQUIAS;
    }

    public List<ParroquiaDTO> getAll() {
        ResponseEntity<ParroquiaDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL(),
                null,
                ParroquiaDTO[].class
        );
        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public ParroquiaDTO getById(Long id) {
        ResponseEntity<ParroquiaDTO> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/{id}",
                id,
                ParroquiaDTO.class
        );
        return response.getBody();
    }

    public ParroquiaDTO create(ParroquiaSaveDTO dto) {
        ResponseEntity<ParroquiaDTO> response = executeRequest(
                HttpMethod.POST,
                GET_URL(),
                dto,
                ParroquiaDTO.class
        );
        return response.getBody();
    }

    public ParroquiaDTO update(ParroquiaSaveDTO dto) {
        ResponseEntity<ParroquiaDTO> response = executeRequest(
                HttpMethod.PUT,
                GET_URL(),
                dto,
                ParroquiaDTO.class
        );
        return response.getBody();
    }

    public void delete(Long id) {
        executeRequest(
                HttpMethod.DELETE,
                GET_URL() + "/" + id,
                null,
                Void.class);
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String token = (String) session.getAttribute("token");
        if (token != null) {
            headers.set("Authorization", "Bearer " + token);
        }

        return headers;
    }

    @Override
    public <T> ResponseEntity<T> executeRequest(
            HttpMethod method,
            String url,
            Object body,
            Class<T> responseType
    ) {
        try {
            HttpEntity<Object> entity = new HttpEntity<>(body, createHeaders());
            return restTemplate.exchange(url, method, entity, responseType);
        } catch (Exception e) {
            throw new RuntimeException("Error al realizar la solicitud HTTP: " + e.getMessage(), e);
        }
    }
}