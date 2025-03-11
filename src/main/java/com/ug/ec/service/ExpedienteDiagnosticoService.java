package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.expedientediagnostico.*;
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
public class ExpedienteDiagnosticoService implements ApiService {

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(ExpedienteDiagnosticoService.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HttpSession session;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.EXPEDIENTE_DIAGNOSTICOS;
    }

    public List<ExpedienteDiagnosticoDTO> getAll() {
        ResponseEntity<ExpedienteDiagnosticoDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL(),
                null,
                ExpedienteDiagnosticoDTO[].class
        );
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new ExpedienteDiagnosticoDTO[0]));
    }

    public ExpedienteDiagnosticoDTO getById(Long id) {
        ResponseEntity<ExpedienteDiagnosticoDTO> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/{id}",
                id,
                ExpedienteDiagnosticoDTO.class
        );
        return response.getBody();
    }

    public ExpedienteDiagnosticoDTO create(ExpedienteDiagnosticoSaveDTO pojo) {
        ResponseEntity<ExpedienteDiagnosticoDTO> response = executeRequest(
                HttpMethod.POST,
                GET_URL(),
                pojo,
                ExpedienteDiagnosticoDTO.class
        );
        return response.getBody();
    }

    public ExpedienteDiagnosticoDTO update(ExpedienteDiagnosticoSaveDTO pojo) {
        ResponseEntity<ExpedienteDiagnosticoDTO> response = executeRequest(
                HttpMethod.PUT,
                GET_URL(),
                pojo,
                ExpedienteDiagnosticoDTO.class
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
            logger.error("Error al realizar la solicitud HTTP", e);
            throw new RuntimeException("Error al realizar la solicitud HTTP: " + e.getMessage(), e);
        }
    }
}
