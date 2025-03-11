package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.permiso.*;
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
public class PermisoService implements ApiService {
    @Autowired
    private HttpSession session;

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(PermisoService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PERMISOS;
    }

    public List<PermisoDTO> getAll() {
        ResponseEntity<PermisoDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL(),
                null,
                PermisoDTO[].class
        );
        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public PermisoDTO getById(Long id) {
        ResponseEntity<PermisoDTO> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/{id}",
                id,
                PermisoDTO.class
        );
        return response.getBody();
    }

    public PermisoDTO create(PermisoSaveDTO pojo) {
        ResponseEntity<PermisoDTO> response = executeRequest(
                HttpMethod.POST,
                GET_URL(),
                pojo,
                PermisoDTO.class
        );
        return response.getBody();
    }

    public PermisoDTO update(PermisoSaveDTO pojo) {
        ResponseEntity<PermisoDTO> response = executeRequest(
                HttpMethod.PUT,
                GET_URL(),
                pojo,
                PermisoDTO.class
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

    public List<PermisoDTO> getByName(String name) {
        ResponseEntity<PermisoDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/name/{name}",
                name,
                PermisoDTO[].class
        );
        return Arrays.asList(Objects.requireNonNull(response.getBody()));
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
