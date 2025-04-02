package com.ug.ec.service;

import com.ug.ec.config.ApiRoutes;
import com.ug.ec.pojos.usuario.UsuarioDTO;
import com.ug.ec.pojos.usuario.UsuarioSaveDTO;
import com.ug.ec.service.api.ApiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class UsuarioService implements ApiService {
    @Autowired
    private HttpSession session;

    @Value("${api.base.url}")
    private String apiBaseUrl;

    @Autowired
    private RestTemplate restTemplate;

    public String GET_URL() {
        return this.apiBaseUrl + ApiRoutes.USUARIOS;
    }

    public List<UsuarioDTO> getAll() {
        ResponseEntity<UsuarioDTO[]> response = executeRequest(
                HttpMethod.GET,
                GET_URL(),
                null,
                UsuarioDTO[].class
        );
        return Arrays.asList(Objects.requireNonNull(response.getBody()));
    }

    public UsuarioDTO getById(Long id) {
        ResponseEntity<UsuarioDTO> response = executeRequest(
                HttpMethod.GET,
                GET_URL() + "/{id}",
                null,
                UsuarioDTO.class,
                Map.of("id", id)
        );
        return response.getBody();
    }

    public UsuarioDTO create(UsuarioSaveDTO pojo) {
        ResponseEntity<UsuarioDTO> response = executeRequest(
                HttpMethod.POST,
                GET_URL(), pojo,
                UsuarioDTO.class
        );
        return response.getBody();
    }

    public UsuarioDTO update(UsuarioSaveDTO pojo) {
        ResponseEntity<UsuarioDTO> response = executeRequest(
                HttpMethod.PUT,
                GET_URL(),
                pojo,
                UsuarioDTO.class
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
                throw new RuntimeException("No se puede eliminar este usuario, ya que está relacionado con un establecimiento.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar el usuario, ya que está relacionado con un establecimiento.");
        }
    }
    public boolean tieneUsuariosAsociados(Long idEstablecimiento) {
        List<UsuarioDTO> usuarios = getAll(); // Obtener todos los usuarios

        // Verificar si algún usuario está asociado al establecimiento
        return usuarios.stream()
                .anyMatch(usuario -> usuario.getEstablecimiento() != null
                        && usuario.getEstablecimiento().getId().equals(idEstablecimiento));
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


    public <T> ResponseEntity<T> executeRequest(
            HttpMethod method,
            String url,
            Object body,
            Class<T> responseType,
            Map<String, Object> uriVariables
    ) {
        try {
            HttpEntity<Object> entity = new HttpEntity<>(body, createHeaders());
            return restTemplate.exchange(url, method, entity, responseType, uriVariables);
        } catch (Exception e) {
            throw new RuntimeException("Error al realizar la solicitud HTTP: " + e.getMessage(), e);
        }
    }
}