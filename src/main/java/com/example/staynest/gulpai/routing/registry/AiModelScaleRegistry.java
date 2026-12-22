package com.example.staynest.gulpai.routing.registry;

import com.example.staynest.gulpai.validation.Validation;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.example.staynest.gulpai.google.constants.GoogleGenAiModelNameConstants.*;

@Service
public class AiModelScaleRegistry {

    private final static int DEFAULT_MODEL_SCALE  = 4;
    private final static int TOTAL_MODELS  = 8;

    private final static String CLASS_NAME = AiModelScaleRegistry.class.getSimpleName();

    private static void addModelScale(int modelScale, String modelName, HashMap<Integer, String> modelScaleMap){

        Validation.validate(modelName, "modelName", CLASS_NAME);

        String previousModelName = modelScaleMap.putIfAbsent(modelScale, modelName);

        if( previousModelName != null){
            throw new IllegalStateException( modelName + " and " + previousModelName + " have same model scale.\n"
                    + "Multiple Models should not have same scale" + " [ " + CLASS_NAME + " ]");
        }
    }

    private static void verifyScales(HashMap<Integer, String> modelScaleMap){

        if(modelScaleMap.size() != TOTAL_MODELS){
            throw new IllegalStateException("Available Model size: " + modelScaleMap.size() + " is not same as total models: "+ TOTAL_MODELS
                    + " [ " + CLASS_NAME + " ]");
        }

        for(int scale = 1; scale <=TOTAL_MODELS; scale++){

            if(!modelScaleMap.containsKey(scale)){
                throw new IllegalStateException("Scale " + scale + " missing in modelScaleMap" + TOTAL_MODELS
                        + " [ " + CLASS_NAME + " ]");
            }
        }
    }

    private final Map<Integer, String> modelScaleMap;

    public AiModelScaleRegistry(){
        HashMap<Integer, String> modelScaleMap = new HashMap<>();

        addModelScale(1, GEMINI_2_5_FLASH_LITE, modelScaleMap);
        addModelScale(2, GEMINI_3_1_FLASH_LITE, modelScaleMap);
        addModelScale(3, GEMINI_3_5_FLASH_LITE, modelScaleMap);
        addModelScale(4, GEMINI_3_FLASH, modelScaleMap);
        addModelScale(5, GEMINI_3_6_FLASH, modelScaleMap);
        addModelScale(6, GEMINI_3_8_FLASH, modelScaleMap);
        addModelScale(7, GEMINI_4_HYDROGEN, modelScaleMap);
        addModelScale(8, GEMINI_HELIUM, modelScaleMap);

        String defaultModel = modelScaleMap.get(DEFAULT_MODEL_SCALE );

        if(defaultModel == null){
            throw new IllegalStateException("Map for default model scale" + DEFAULT_MODEL_SCALE  + " not found" + " [ " + CLASS_NAME + " ]");
        }

        verifyScales(modelScaleMap);

        this.modelScaleMap = Map.copyOf(modelScaleMap);
    }

    public Map<Integer, String> getModelScaleMap(){

        return this.modelScaleMap;
    }

    public int getDefaultModelScale(){
        return DEFAULT_MODEL_SCALE;
    }
}
