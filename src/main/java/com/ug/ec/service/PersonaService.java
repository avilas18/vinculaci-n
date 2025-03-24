package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.persona.*;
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
public class PersonaService implements ApiService {
    @Autowired
    private HttpSession session;

    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(PersonaService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.PERSONAS;
    }

    public List<PersonaDTO> getAll() {
        ResponseEntity<PersonaDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL(),
                null,
                PersonaDTO[].class
        );
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new PersonaDTO[0]));
    }

    public PersonaDTO getById(Long id) {
        ResponseEntity<PersonaDTO> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/{id}",
                id,
                PersonaDTO.class
        );
        return response.getBody();
    }

    public PersonaDTO getByCedula(String cedula) {
        String url = GET_URL() + "/cedula/{cedula}";

        ResponseEntity<PersonaDTO> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                new HttpEntity<>(createHeaders()),
                PersonaDTO.class,
                cedula // Aquí se pasa como parámetro
        );

        return response.getBody();
    }

    public PersonaDTO create(PersonaSaveDTO pojo) {
        ResponseEntity<PersonaDTO> response = executeRequest(
                HttpMethod.POST,
                GET_URL(),
                pojo,
                PersonaDTO.class
        );
        return response.getBody();
    }

    public PersonaDTO update(PersonaSaveDTO pojo) {
        ResponseEntity<PersonaDTO> response = executeRequest(
                HttpMethod.PUT,
                GET_URL(),
                pojo,
                PersonaDTO.class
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
                throw new RuntimeException("No se puede eliminar este persona, ya que está relacionada con la tabla pacientes.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar la persona, ya que está relacionada con la tabla pacientes.", e);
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
            HttpEntity<Object> entity = new HttpEntity<>(body, createHeaders());
            return restTemplate.exchange(url, method, entity, responseType);
        } catch (Exception e) {
            throw new RuntimeException("Error al realizar la solicitud HTTP: " + e.getMessage(), e);
        }
    }
}