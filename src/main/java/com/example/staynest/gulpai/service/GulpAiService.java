package com.example.staynest.gulpai.service;

import com.example.staynest.gulpai.google.GoogleGenAiService;
import com.example.staynest.gulpai.routing.AiRoutingService;
import org.springframework.stereotype.Service;

@Service
public class GulpAiService {

    private final AiRoutingService aiRoutingService;

    public GulpAiService(
            AiRoutingService aiRoutingService
    ){
        this.aiRoutingService = aiRoutingService;
    }


    public String generateResponse(String message){

        return this.aiRoutingService.generateResponse(message);
    }
}
