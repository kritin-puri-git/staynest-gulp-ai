package com.example.staynest.gulpai.routing;

import com.example.staynest.gulpai.decision.GoogleGenAiDecisionService;
import com.example.staynest.gulpai.google.GoogleGenAiService;
import com.example.staynest.gulpai.routing.registry.AiModelScaleRegistry;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AiRoutingService {

    private final Map<Integer, String> modelScaleMap;

    private final GoogleGenAiDecisionService decisionService;

    private final GoogleGenAiService googleGenAiService;

    private final int defaultModelScale;

    public AiRoutingService(
            AiModelScaleRegistry aiModelScaleRegistry,
            GoogleGenAiDecisionService decisionService,
            GoogleGenAiService googleGenAiService
    ){
        this.modelScaleMap = aiModelScaleRegistry.getModelScaleMap();
        this.decisionService = decisionService;
        this.defaultModelScale = aiModelScaleRegistry.getDefaultModelScale();

        this.googleGenAiService = googleGenAiService;
    }


    public String generateResponse(String message){

        int modelScale = this.decisionService.decideModelScale(message);

        modelScale = this.modelScaleMap.get(modelScale) == null ? defaultModelScale : modelScale;

        System.out.println();
        System.out.println("Model used: " + this.modelScaleMap.get(modelScale));
        System.out.println();

        int totalModels = modelScaleMap.size();

        for(int i = 0; i < totalModels; i++){

            int scale = (i + modelScale) % totalModels;

            scale = scale == 0 ? totalModels : scale;

            try {

                return this.googleGenAiService.generateResponse(this.modelScaleMap.get(scale), message);

            } catch (Exception _) {

            }
        }
        return "Keep it slow dammit!";
    }

}