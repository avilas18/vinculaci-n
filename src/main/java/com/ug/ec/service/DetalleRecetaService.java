package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.detallereceta.*;
import com.ug.ec.service.api.ApiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class DetalleRecetaService implements ApiService {

    @Autowired
    private HttpSession session;

    @Value("${api.base.url}")
    private String apiBaseUrl;

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.DETALLE_RECETA;
    }

    public List<DetalleRecetaDTO> getAll() {
        ResponseEntity<DetalleRecetaDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL(),
                null,
                DetalleRecetaDTO[].class
        );
        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public DetalleRecetaDTO getById(Long id) {
        ResponseEntity<DetalleRecetaDTO> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/{id}",
                id,
                DetalleRecetaDTO.class
        );
        return response.getBody();
    }

    public DetalleRecetaDTO create(DetalleRecetaSaveDTO pojo) {
        ResponseEntity<DetalleRecetaDTO> response = executeRequest(
                HttpMethod.POST,
                GET_URL(),
                pojo,
                DetalleRecetaDTO.class
        );
        return response.getBody();
    }

    public DetalleRecetaDTO update(DetalleRecetaSaveDTO pojo) {
        ResponseEntity<DetalleRecetaDTO> response = executeRequest(
                HttpMethod.PUT,
                GET_URL(),
                pojo,
                DetalleRecetaDTO.class
        );
        return response.getBody();
    }

    public void delete(Long id) {
        executeRequest(
                HttpMethod.DELETE,
                GET_URL() + "/" + id,
                null,
                Void.class
        );
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Agregar el token a los encabezados de la solicitud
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
            // Crear HttpEntity con los datos (si hay) y encabezados
            HttpEntity<Object> entity = new HttpEntity<>(body, createHeaders());

            // Realizar la solicitud con RestTemplate
            return restTemplate.exchange(url, method, entity, responseType);
        } catch (Exception e) {
            // Manejar excepciones
            throw new RuntimeException("Error al realizar la solicitud HTTP: " + e.getMessage(), e);
        }
    }
}
