package com.infiproton.springaidemo.service;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AiService {

    private final ChatClient chatClient;

    public String ask(String prompt) {
        return chatClient.prompt().user(prompt).call().content();
    }
}
