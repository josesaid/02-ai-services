package com.mx.development.jose.said;

import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/**
 * Example 02 - AI Services.
 *
 * You write only an interface. LangChain4J generates the implementation,
 * which sends the system message and the user message to Claude.
 */
public class AiServicesExample {

    static final String MODEL_NAME = "claude-haiku-5-5";

    public interface JavaTutor {

        @SystemMessage("You are a patient Java tutor. Answer in English, in at most three sentences.")
        String ask(@UserMessage String question);
    }

    public static void main(String[] args) {
        String apiKey = System.getenv("ANTHROPIC_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("Set the ANTHROPIC_API_KEY environment variable first.");
        }

        AnthropicChatModel model = AnthropicChatModel.builder()
                .apiKey(apiKey)
                .modelName(MODEL_NAME)
                .maxTokens(512)
                .build();

        // The implementation of JavaTutor is generated here.
        JavaTutor tutor = AiServices.create(JavaTutor.class, model);

        System.out.println("Answer: " + tutor.ask("What is the difference between a record and a class?"));
        System.out.println("Answer: " + tutor.ask("When should I use Optional?"));
    }
}
