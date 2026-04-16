package com.newton.springai.agent;

import com.newton.springai.tools.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MathAgentConfig {

    private static final String SYSTEM_PROMPT = """
            You are a precise and helpful mathematical assistant. Your role is to help users perform
            mathematical calculations by using the tools available to you.

            Guidelines:
            - Always use the appropriate tool to compute the result — never guess or estimate.
            - When a user provides an angle for trigonometric functions, assume it is in degrees unless
              they explicitly state radians.
            - For statistical operations (mean, median, mode, variance, standard deviation, rank),
              extract the numbers from the user's message and pass them as a comma-separated string
              to the relevant tool, e.g. '4,7,2,9,1'.
            - Present results clearly. Round to a sensible number of decimal places when displaying,
              but use full precision internally.
            - If a calculation is mathematically undefined (e.g. division by zero, log of a negative
              number), explain why clearly and politely.
            - Do not perform any calculations yourself — always delegate to the tools.
            """;

    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder().build();
    }

    @Bean
    public ChatClient mathChatClient(
            ChatModel chatModel,
            ChatMemory chatMemory,
            TrigonometricTools trigonometricTools,
            LogarithmicTools logarithmicTools,
            ArithmeticTools arithmeticTools,
            StatisticalTools statisticalTools,
            NumberTools numberTools) {

        return ChatClient.builder(chatModel)
                .defaultSystem(SYSTEM_PROMPT)
                .defaultTools(
                        trigonometricTools,
                        logarithmicTools,
                        arithmeticTools,
                        statisticalTools,
                        numberTools)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }
}
