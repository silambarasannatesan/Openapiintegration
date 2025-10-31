package com.simbu.aiintegration;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class OpenAIController {

    private final OpenAIService openAIService;

    public OpenAIController(OpenAIService openAIService) {
        this.openAIService = openAIService;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {
        return openAIService.ask(prompt);
    }
}
