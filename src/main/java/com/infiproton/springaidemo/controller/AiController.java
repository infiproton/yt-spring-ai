package com.infiproton.springaidemo.controller;

import com.infiproton.springaidemo.dto.AskAiRequest;
import com.infiproton.springaidemo.dto.AskAiResponse;
import com.infiproton.springaidemo.service.AiApplicationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@AllArgsConstructor
class AiController {

    private final AiApplicationService aiApplicationService;

    @PostMapping("/ask")
    public AskAiResponse ask(@RequestBody AskAiRequest request) {
        return aiApplicationService.ask(request);
    }

}
