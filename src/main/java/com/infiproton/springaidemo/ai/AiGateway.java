package com.infiproton.springaidemo.ai;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AiGateway {
    private final ChatClient chatClient;

    public String ask(String question) {
        return chatClient.prompt()
                .user(String.format(AiPrompts.SIMPLE_QA, question))
                .call().content();
    }
}
