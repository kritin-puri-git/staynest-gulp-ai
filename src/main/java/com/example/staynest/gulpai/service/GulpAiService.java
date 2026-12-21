package com.example.staynest.gulpai.service;

import org.springframework.stereotype.Service;

@Service
public class GulpAiService {

    private final GoogleAiService googleAiService;

    public GulpAiService(
            GoogleAiService googleAiService
    ){
        this.googleAiService = googleAiService;
    }


    public String generateResponse(String message){

        return this.googleAiService.generateMediumLevelResponse(message);
    }
}
