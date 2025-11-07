package com.simbu.aiintegration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/huggingface")
@CrossOrigin(origins = "*")
public class HuggingFaceAIController {

    @Autowired
    private HuggingFaceService huggingFaceService;

    /**
     * Text generation endpoint
     * Example:
     * GET http://localhost:8080/api/huggingface/generate?prompt=Hello%20AI
     */
    @GetMapping("/generate")
    public String generateText(@RequestParam String prompt) {
        return huggingFaceService.generateText(prompt);
    }

    /**
     * Embedding endpoint (optional – if you later switch to embedding models)
     * Example:
     * GET http://localhost:8080/api/huggingface/embed?text=AI%20integration
     */
    @GetMapping("/embed")
    public String embedText(@RequestParam String text) {
        return huggingFaceService.generateEmbedding(text);
    }
}