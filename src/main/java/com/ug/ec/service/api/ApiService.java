package com.ug.ec.service.api;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

public interface ApiService {
    <T> ResponseEntity<T> executeRequest(
            HttpMethod method,
            String url,
            Object body,
            Class<T> responseType
    );
}
