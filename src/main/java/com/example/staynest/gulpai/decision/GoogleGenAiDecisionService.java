package com.example.staynest.gulpai.decision;

import org.springframework.ai.decision.DecisionModel;
import org.springframework.ai.decision.DecisionOptions;
import org.springframework.ai.decision.DecisionPrompt;
import org.springframework.ai.decision.DecisionResponse;
import org.springframework.ai.decision.question.ChoiceQuestion;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.staynest.gulpai.google.constants.GoogleGenAiModelNameConstants.*;

@Service
public class GoogleGenAiDecisionService {

    private static final String MODEL_SCALE_KEY = "model-scale";

    private final DecisionModel decisionModel;

    public GoogleGenAiDecisionService(
            DecisionModel decisionModel
    ){
        this.decisionModel = decisionModel;
    }

    public int decideModelScale(String message){

        ChoiceQuestion choiceQuestion = ChoiceQuestion.builder()
                .text("What level of AI capability is required to answer this message?")
                .option("1", "Greetings and casual conversation")
                .option("2", "Simple factual questions")
                .option("3", "Basic explanations")
                .option("4", "Moderately complex questions")
                .option("5", "Technical analysis")
                .option("6", "Complex reasoning and debugging")
                .option("7", "Advanced multi-step reasoning")
                .option("8", "Highly complex expert-level problems")
                .build();

        List<String> models = List.of(
                GEMINI_DECISION_1,
                GEMINI_DECISION_2
        );


        for(String model : models){
            try {
                return getResult(model, message, choiceQuestion);
            } catch (Exception _) {

            }
        }

        return 0;
    }


    private int getResult(String modelName, String message, ChoiceQuestion choiceQuestion){

        DecisionPrompt prompt = DecisionPrompt.builder()
                .text(message)
                .options(
                        DecisionOptions.builder()
                                .model(modelName)
                                .build()
                )
                .question(
                        MODEL_SCALE_KEY,
                        choiceQuestion
                )
                .build();

        DecisionResponse response = this.decisionModel.call(prompt);

        return Integer.parseInt(
                response.getChoice(MODEL_SCALE_KEY).getValue()
        );
    }

}
