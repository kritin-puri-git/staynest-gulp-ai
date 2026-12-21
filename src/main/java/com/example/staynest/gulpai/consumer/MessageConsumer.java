package com.example.staynest.gulpai.consumer;

import bz.stub.parallelconsumer.reactor.ReactorProcessor;
import com.example.staynest.gulpai.domain.EventDomain;
import com.example.staynest.gulpai.domain.UserMessageDomain;
import com.example.staynest.gulpai.enums.MessageType;
import com.example.staynest.gulpai.service.GulpAiService;
import jakarta.annotation.PostConstruct;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.List;

@Component
public class MessageConsumer {


    private static final String KAFKA_STAYNEST_CHAT_MESSAGE_DATA_TOPIC = "staynest.chat.messages";
    private static final String KAFKA_STAYNEST_GULP_AI_MESSAGE_DATA_TOPIC = "staynest.gulpai.messages";
    private static final String GULP_AI_USER = "2ee32cd6-1d7d-4d48-8005-70a6f9653f19";

    private static final String MESSAGE_TYPE_KEY = "type";

    private final ReactorProcessor<String, String> reactorProcessor;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    private final GulpAiService gulpAiService;

    public MessageConsumer(
            ReactorProcessor<String, String> reactorProcessor,
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper,
            GulpAiService gulpAiService
    ){
        this.reactorProcessor = reactorProcessor;
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
        this.gulpAiService = gulpAiService;
    }


    @PostConstruct
    public void start(){

        this.reactorProcessor.subscribe(List.of(KAFKA_STAYNEST_GULP_AI_MESSAGE_DATA_TOPIC) );

        this.reactorProcessor.react(recordContexts ->
                Flux.fromStream(recordContexts.streamConsumerRecords())
                        .flatMap(record-> processIncomingMessage(record.value()) )
                        .then()
        );
    }


    private Mono<Void> processIncomingMessage(String json){

        JsonNode jsonNode = objectMapper.readTree(json);

        if(!MessageType.USER_MESSAGE.name().equals(jsonNode.path(MESSAGE_TYPE_KEY).asString()))
            return Mono.empty();

        UserMessageDomain userMessageDomain = this.objectMapper.treeToValue(jsonNode.path("data"), UserMessageDomain.class);

        String message = this.gulpAiService.generateResponse(userMessageDomain.message());

        UserMessageDomain userMessageDomainResult = new UserMessageDomain(
                "RE:"+userMessageDomain.clientMessageId(),
                userMessageDomain.conversationId(),
                GULP_AI_USER,
                userMessageDomain.senderId(),
                "TEXT",
                message,
                Instant.now()
        );

        EventDomain<UserMessageDomain> event = new EventDomain<>(
                MessageType.USER_MESSAGE,
                userMessageDomainResult
        );

        return Mono.fromFuture( ()->
                        this.kafkaTemplate.send(
                                KAFKA_STAYNEST_CHAT_MESSAGE_DATA_TOPIC,
                                this.objectMapper.writeValueAsString(event)
                        )
                )
                .then();
    }
}
