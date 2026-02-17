package com.projeto.estudomensageria.service;

import com.projeto.estudomensageria.dto.LogRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class LogClientService {

    private final WebClient webClient;

    public LogClientService() {
        this.webClient = WebClient.builder()
                .baseUrl("http://localhost:8082") // Log API port
                .build();
    }

    public void sendLog(String event, String message, Long orderID) {
        LogRequest logData = new LogRequest(event, message, orderID);

        webClient.post()
                .uri("/api/v1/logs") // Log API endpoint
                .bodyValue(logData)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}