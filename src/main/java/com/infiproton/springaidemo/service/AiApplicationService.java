package com.infiproton.springaidemo.service;

import com.infiproton.springaidemo.ai.AiGateway;
import com.infiproton.springaidemo.dto.AskAiRequest;
import com.infiproton.springaidemo.dto.AskAiResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AiApplicationService {

    private final AiGateway aiGateway;

    public AskAiResponse ask(AskAiRequest request) {
        long start = System.currentTimeMillis();
        String answer = aiGateway.ask(request.question());

        long timeTaken = System.currentTimeMillis() - start;

        return new AskAiResponse(answer, "openai", timeTaken);
    }
}
