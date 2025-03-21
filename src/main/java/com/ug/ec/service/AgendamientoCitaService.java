
package com.ug.ec.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.agendamientocita.AgendaCitaDTO;
import com.ug.ec.pojos.agendamientocita.AgendaCitaSaveDTO;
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
public class AgendamientoCitaService implements ApiService {
    @Autowired
    private HttpSession session;

    @Value("${api.base.url}")
    private String apiBaseUrl;

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.AGENDA_CITA_MEDICAS;
    }

    public List<AgendaCitaDTO> getAll() {
        ResponseEntity<AgendaCitaDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL(),
                null,
                AgendaCitaDTO[].class
        );
        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public AgendaCitaDTO getById(Long id) {
        ResponseEntity<AgendaCitaDTO> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/{id}",
                id,
                AgendaCitaDTO.class
        );
        return response.getBody();
    }

    public AgendaCitaDTO create(AgendaCitaSaveDTO pojo) {
        try {
            // Convertir el DTO a JSON para ver qué se está enviando
            ObjectMapper objectMapper = new ObjectMapper();
            String json = objectMapper.writeValueAsString(pojo);
            System.out.println("JSON enviado: " + json);  // O usa un logger aquí

            ResponseEntity<AgendaCitaDTO> response = executeRequest(
                    HttpMethod.POST,
                    GET_URL(), pojo,
                    AgendaCitaDTO.class
            );
            return response.getBody();
        } catch (Exception e) {
            throw new RuntimeException("Error al convertir el DTO a JSON: " + e.getMessage(), e);
        }
    }

    public AgendaCitaDTO update(AgendaCitaSaveDTO pojo) {
        ResponseEntity<AgendaCitaDTO> response = executeRequest(
                HttpMethod.PUT,
                GET_URL(),
                pojo,
                AgendaCitaDTO.class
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
