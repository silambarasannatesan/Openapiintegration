package com.simbu.aiintegration;


import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.service.OpenAiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OpenAIService {
    @Value("${openai.api.key}")
    private String apiKey;

    public String ask(String prompt) {
        OpenAiService service = new OpenAiService(apiKey);
        CompletionRequest request = CompletionRequest.builder()
                .model("gpt-3.5-turbo-instruct")
                .prompt(prompt)
                .maxTokens(150)
                .build();
        return service.createCompletion(request)
                .getChoices()
                .get(0)
                .getText();
    }
}
