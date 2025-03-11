
package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.citamedica.*;
import com.ug.ec.service.api.ApiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class CitaMedicaService implements ApiService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(CitaMedicaService.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HttpSession session;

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

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.CITAS_MEDICAS;
    }

    public List<CitaMedicaDTO> getAll() {
        ResponseEntity<CitaMedicaDTO[]> response = restTemplate.getForEntity(GET_URL(), CitaMedicaDTO[].class);
        return Arrays.asList(Objects.requireNonNullElse(response.getBody(), new CitaMedicaDTO[0]));
    }

    public CitaMedicaDTO create(CitaMedicaSaveDTO pojo) {
        return restTemplate.exchange(GET_URL(), HttpMethod.POST, new HttpEntity<>(pojo), CitaMedicaDTO.class).getBody();
    }

    public CitaMedicaDTO getById(Long id) {
        return restTemplate.getForObject(
                GET_URL() + "/{id}",
                CitaMedicaDTO.class,
                id
        );
    }

    public CitaMedicaDTO update(CitaMedicaSaveDTO pojo) {
        return restTemplate.exchange(
                GET_URL(),
                HttpMethod.PUT,
                new HttpEntity<>(pojo),
                CitaMedicaDTO.class
        ).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(GET_URL() + "/" + id);
    }

    @Override
    public <T> ResponseEntity<T> executeRequest(HttpMethod method, String url, Object body, Class<T> responseType) {
        return null;
    }
}
