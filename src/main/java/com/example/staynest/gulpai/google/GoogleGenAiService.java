package com.example.staynest.gulpai.google;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


@Service
public class GoogleGenAiService {



    private final ChatClient client;

    public GoogleGenAiService(
            @Qualifier("googleChatClient")
            ChatClient client
    ){
        this.client = client;
    }

    public String generateResponse(String model, String message){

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
