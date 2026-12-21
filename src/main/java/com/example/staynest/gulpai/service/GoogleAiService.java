package com.example.staynest.gulpai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class GoogleAiService {

    private static final String MEDIUM_LEVEL_MODEL = "gemini-3.5-flash-lite";

    private final ChatClient client;

    public GoogleAiService(
            @Qualifier("googleChatClient")
            ChatClient client
    ){
        this.client = client;
    }

    public String generateMediumLevelResponse(String message){

        return generateResponse(MEDIUM_LEVEL_MODEL, message);
    }

    private String generateResponse(String model, String message){

        return this.client
                .prompt()
                .options(
                        GoogleGenAiChatOptions.builder()
                                .model(model)
                )
                .user(message)
                .call()
                .content();
    }

}
