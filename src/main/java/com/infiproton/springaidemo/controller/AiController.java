package com.infiproton.springaidemo.controller;

import com.infiproton.springaidemo.service.AiService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/")
@AllArgsConstructor
class AiController {

    private final AiService aiService;

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {
        return aiService.ask(prompt);
    }

}
