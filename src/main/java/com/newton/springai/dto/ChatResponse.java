package com.newton.springai.dto;

public record ChatResponse(
        String response,
        String conversationId
) {}
