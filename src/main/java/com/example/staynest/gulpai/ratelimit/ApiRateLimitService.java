package com.example.staynest.gulpai.ratelimit;

import com.example.staynest.gulpai.google.registry.GoogleGenAiModelRegistry;
import com.example.staynest.gulpai.modals.AiRateLimitData;
import com.example.staynest.gulpai.routing.registry.AiModelScaleRegistry;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ApiRateLimitService {



    private static void verifyModelRateLimits(Map<String, AiRateLimitData> modelRateLimitMap, Map<Integer, String> modelScaleMap){

        Iterable<String> modelNames = modelScaleMap.values();

        for(String modelName : modelNames){

            if(!modelRateLimitMap.containsKey(modelName)){
                throw new IllegalStateException("Model: '" + modelName + "' missing rate limit data"
                        + " [ " + ApiRateLimitService.class + " ]");
            }
        }

    }

    public ApiRateLimitService(
            GoogleGenAiModelRegistry googleGenAiModelRegistry,
            AiModelScaleRegistry aiModelScaleRegistry
    ){

        verifyModelRateLimits(googleGenAiModelRegistry.getModelRateLimitMap(), aiModelScaleRegistry.getModelScaleMap());
    }

}
