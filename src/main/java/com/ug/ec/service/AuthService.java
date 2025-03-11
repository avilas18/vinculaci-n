package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.service.api.ApiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService implements ApiService {
    @Value("${api.base.url}")
    private String apiBaseUrl;

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.LOGIN;
    }

    public Map<String, Object> login(String username, String password) {
        // Crear el JSON de la petición
        Map<String, String> loginRequest = Map.of(
                "username", username,
                "password", password
        );

//         Llamar al método executeRequest para hacer la petición
        ResponseEntity<Map> response = executeRequest(
                HttpMethod.POST,
                GET_URL(),
                loginRequest,
                Map.class
        );

        logger.info("Respuesta del login: {}", response.getBody());
        // Retornar el cuerpo de la respuesta
        return response.getBody();
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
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
            ResponseEntity<T> response = restTemplate.exchange(url, method, entity, responseType);

            // Verificar si la respuesta es un error 401 (Unauthorized)
            if (response.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                // Aquí puedes obtener el cuerpo de la respuesta con el mensaje de error
                logger.error("Error de credenciales: {}", response.getBody());
            }

            return response;
        } catch (Exception e) {
            // Manejar otras excepciones generales
            logger.error("Error general en la solicitud: {}", e.getMessage());
            throw new RuntimeException("Error de credenciales usuario o contraseña incorrectos");
        }
    }

}
