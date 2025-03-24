package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.paciente.PacienteDTO;
import com.ug.ec.pojos.paciente.PacienteSaveDTO;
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
public class PacienteService implements ApiService {
    @Autowired
    private HttpSession session;

    @Value("${api.base.url}")
    private String apiBaseUrl;

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PACIENTES;
    }

    public List<PacienteDTO> getAll() {
        ResponseEntity<PacienteDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL(),
                null,
                PacienteDTO[].class
        );
        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public PacienteDTO getById(Long id) {
        ResponseEntity<PacienteDTO> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/{id}",
                id,
                PacienteDTO.class
        );
        return response.getBody();
    }

    public PacienteDTO create(PacienteSaveDTO pojo) {
        ResponseEntity<PacienteDTO> response = executeRequest(
                HttpMethod.POST,
                GET_URL(), pojo,
                PacienteDTO.class
        );
        return response.getBody();
    }

    public PacienteDTO update(PacienteSaveDTO pojo) {
        ResponseEntity<PacienteDTO> response = executeRequest(
                HttpMethod.PUT,
                GET_URL(),
                pojo,
                PacienteDTO.class
        );
        return response.getBody();
    }

    public void delete(Long id) {
        try {
            ResponseEntity<Void> response = executeRequest(
                    HttpMethod.DELETE,
                    GET_URL() + "/" + id,
                    null,
                    Void.class
            );

            if (response.getStatusCode() != HttpStatus.NO_CONTENT) {
                throw new RuntimeException("No se puede eliminar persona, ya que está relacionada con las siguientes tablas: pacientes, establecimientos, contactos.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar la persona, ya que está relacionada con las siguientes tablas: pacientes, establecimientos, contactos.", e);
        }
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

