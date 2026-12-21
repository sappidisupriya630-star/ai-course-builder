package com.yourname.ai_course_builder.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class AiService {

    // Tried in order. A model that returns 404 is skipped.
    private static final List<String> MODELS = List.of(
            "gemini-3.5-flash-lite", "gemini-3.8-flash");

    private final RestClient restClient;
    private final String apiKey;

    public AiService(@Value("${gemini.api.key}") String apiKey) {
        this.apiKey = apiKey;
        this.restClient = RestClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com/v1beta/models")
                .build();
    }

    public String ask(String prompt) {
        Map<String, Object> body = Map.of(
                "contents", List.of(Map.of("parts", List.of(Map.of("text", prompt)))));

        List<String> errors = new ArrayList<>();
        RestClientResponseException last = null;

        for (String model : MODELS) {
            for (int attempt = 1; attempt <= 4; attempt++) {
                try {
                    return call(model, body);
                } catch (RestClientResponseException e) {
                    last = e;
                    int status = e.getStatusCode().value();
                    if (status == 404) { // model unavailable: next model
                        errors.add(model + ": 404");
                        break;
                    }
                    if (status != 503 && status != 429)
                        throw e; // real error: stop
                    if (attempt == 4)
                        errors.add(model + ": " + status + " (busy)");
                    else
                        sleep(3000L * attempt);
                }
            }
        }
        System.err.println("All Gemini models failed: " + errors);
        throw last;
    }

    private String call(String model, Map<String, Object> body) {
        Map<?, ?> response = restClient.post()
                .uri("/" + model + ":generateContent")
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(Map.class);

        List<?> candidates = (List<?>) response.get("candidates");
        Map<?, ?> first = (Map<?, ?>) candidates.get(0);
        Map<?, ?> content = (Map<?, ?>) first.get("content");
        List<?> parts = (List<?>) content.get("parts");

        StringBuilder text = new StringBuilder();
        for (Object p : parts) {
            Object t = ((Map<?, ?>) p).get("text");
            if (t != null)
                text.append(t);
        }
        return text.toString();
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }
}