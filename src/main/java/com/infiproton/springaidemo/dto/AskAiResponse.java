package com.infiproton.springaidemo.dto;

public record AskAiResponse(
        String answer,
        String model,
        long processingTimeMs
) {
}
