package com.backend.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.backend.dto.LogRequestDTO;

@Service
public class LoggerService {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String LOGGER_URL =
            "http://localhost:5185/api/log";

    public void log(String level,
                    String service,
                    String message) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        LogRequestDTO request =
                new LogRequestDTO(level, service, message);

        HttpEntity<LogRequestDTO> entity =
                new HttpEntity<>(request, headers);

        try {

            restTemplate.postForEntity(
                    LOGGER_URL,
                    entity,
                    String.class
            );

        } catch (Exception e) {

            System.out.println("Logger Service Down");

        }

    }

}