package com.newton.springai.controller;

import com.newton.springai.dto.ChatRequest;
import com.newton.springai.dto.ChatResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/math")
public class MathAgentController {

    private static final Logger log = LoggerFactory.getLogger(MathAgentController.class);

    private final ChatClient mathChatClient;

    public MathAgentController(ChatClient mathChatClient) {
        this.mathChatClient = mathChatClient;
    }

    /**
     * Send a natural-language math question to the agent.
     * Optionally supply a conversationId to continue an existing conversation.
     * If omitted, a new conversation is started and its ID is returned.
     */
    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        String conversationId = (request.conversationId() != null && !request.conversationId().isBlank())
                ? request.conversationId()
                : UUID.randomUUID().toString();

        log.info("Chat request — conversation: {}, message: {}", conversationId, request.message());

        String response = mathChatClient.prompt()
                .user(request.message())
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();

        log.info("Chat response — conversation: {}", conversationId);

        return ResponseEntity.ok(new ChatResponse(response, conversationId));
    }

    /**
     * Health check endpoint.
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Math Agent is up and running");
    }
}
