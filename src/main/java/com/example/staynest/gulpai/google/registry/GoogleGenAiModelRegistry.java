package com.example.staynest.gulpai.google.registry;

import com.example.staynest.gulpai.google.GoogleGenAiService;
import com.example.staynest.gulpai.modals.AiRateLimitData;
import com.example.staynest.gulpai.validation.Validation;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

import static com.example.staynest.gulpai.google.constants.GoogleGenAiModelNameConstants.*;

import static com.example.staynest.gulpai.google.constants.GoogleGenAiModelRateLimitConstants.*;

@Component
public class GoogleGenAiModelRegistry {

    private static final String CLASS_NAME = GoogleGenAiModelRegistry.class.getSimpleName();

    private static void addRateLimitData(String modelName, int rateLimitPerMinute, int rateLimitPerDay, Map<String, AiRateLimitData> modelRateLimitMap){

        Validation.validate(modelName, "modelName", CLASS_NAME);

        if (rateLimitPerMinute < 0 || rateLimitPerDay < 0) {
            throw new IllegalStateException(
                    "Invalid rate limits for model: " + modelName
            );
        }

        AiRateLimitData previousRateLimits = modelRateLimitMap.put(
                modelName,
                new AiRateLimitData(
                        rateLimitPerMinute,
                        rateLimitPerDay
                )
        );

        if( previousRateLimits != null){
            throw new IllegalStateException( modelName + " cannot have multiple rate limits "
                    + " [ " + CLASS_NAME + " ]");
        }
    }

    private final Map<String, AiRateLimitData> modelRateLimitMap;

    public GoogleGenAiModelRegistry(){
        Map<String, AiRateLimitData> modelRateLimitMap = new HashMap<>();

        addRateLimitData(GEMINI_HELIUM, GEMINI_HELIUM_RATE_LIMIT_PER_MINUTE, GEMINI_HELIUM_RATE_LIMIT_PER_DAY, modelRateLimitMap);
        addRateLimitData(GEMINI_4_HYDROGEN, GEMINI_4_HYDROGEN_RATE_LIMIT_PER_MINUTE, GEMINI_4_HYDROGEN_RATE_LIMIT_PER_DAY, modelRateLimitMap);
        addRateLimitData(GEMINI_3_8_FLASH, GEMINI_3_8_FLASH_RATE_LIMIT_PER_MINUTE, GEMINI_3_8_FLASH_RATE_LIMIT_PER_DAY, modelRateLimitMap);
        addRateLimitData(GEMINI_3_6_FLASH, GEMINI_3_6_FLASH_RATE_LIMIT_PER_MINUTE, GEMINI_3_6_FLASH_RATE_LIMIT_PER_DAY, modelRateLimitMap);
        addRateLimitData(GEMINI_3_FLASH, GEMINI_3_FLASH_RATE_LIMIT_PER_MINUTE, GEMINI_3_FLASH_RATE_LIMIT_PER_DAY, modelRateLimitMap);
        addRateLimitData(GEMINI_3_5_FLASH_LITE, GEMINI_3_5_FLASH_LITE_RATE_LIMIT_PER_MINUTE, GEMINI_3_5_FLASH_LITE_RATE_LIMIT_PER_DAY, modelRateLimitMap);
        addRateLimitData(GEMINI_3_1_FLASH_LITE, GEMINI_3_1_FLASH_LITE_RATE_LIMIT_PER_MINUTE, GEMINI_3_1_FLASH_LITE_RATE_LIMIT_PER_DAY, modelRateLimitMap);
        addRateLimitData(GEMINI_2_5_FLASH_LITE, GEMINI_2_5_FLASH_LITE_RATE_LIMIT_PER_MINUTE, GEMINI_2_5_FLASH_LITE_RATE_LIMIT_PER_DAY, modelRateLimitMap);


        addRateLimitData(GEMINI_DECISION_1, GEMINI_DECISION_1_RATE_LIMIT_PER_MINUTE, GEMINI_DECISION_1_RATE_LIMIT_PER_DAY, modelRateLimitMap);
        addRateLimitData(GEMINI_DECISION_2, GEMINI_DECISION_2_RATE_LIMIT_PER_MINUTE, GEMINI_DECISION_2_RATE_LIMIT_PER_DAY, modelRateLimitMap);

        this.modelRateLimitMap = Map.copyOf(modelRateLimitMap);


        Validation.validate(this.modelRateLimitMap, "modelRateLimitMap", CLASS_NAME);
    }

    public Map<String, AiRateLimitData> getModelRateLimitMap(){
        return this.modelRateLimitMap;
    }
}
