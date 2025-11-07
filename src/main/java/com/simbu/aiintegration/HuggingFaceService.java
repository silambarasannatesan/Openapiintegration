package com.simbu.aiintegration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class HuggingFaceService {

    @Value("${huggingface.api.key}")
    private String apiKey;

    @Value("${huggingface.model.text:HuggingFaceH4/zephyr-7b-beta}")
    private String textModel;

    @Value("${huggingface.model.embed:sentence-transformers/all-MiniLM-L6-v2}")
    private String embedModel;

    private final RestTemplate restTemplate = new RestTemplate();

    public String generateText(String prompt) {
        return callHuggingFaceAPI(textModel, prompt);
    }

    public String generateEmbedding(String text) {
        return callHuggingFaceAPI(embedModel, text);
    }

    private String callHuggingFaceAPI(String model, String input) {
        // ✅ Correct URL format for router-based inference
        String modelUrl = "https://router.huggingface.co/hf-inference/models/" + model;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("inputs", input);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(modelUrl, entity, String.class);
            return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            return "Error calling Hugging Face API: " + e.getMessage();
        }
    }
}