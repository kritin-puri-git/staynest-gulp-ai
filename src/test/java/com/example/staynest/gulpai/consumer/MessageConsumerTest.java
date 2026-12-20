package com.example.staynest.gulpai.consumer;

import bz.stub.parallelconsumer.reactor.ReactorProcessor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class MessageConsumerTest {

    @Mock
    private ReactorProcessor<String, String> reactorProcessor;
    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;
    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private MessageConsumer consumer;


    private static final String KAFKA_STAYNEST_GULP_AI_MESSAGE_DATA_TOPIC = "staynest.gulpai.messages";


    @Test
    public void shouldSubscribeToGulpAiTopic(){

        this.consumer.start();

        Mockito.verify(reactorProcessor, Mockito.times(1))
                .subscribe(List.of(KAFKA_STAYNEST_GULP_AI_MESSAGE_DATA_TOPIC));
    }

    @Test
    public void shouldRegisterMessageProcessingCallback(){

        this.consumer.start();

        Mockito.verify(reactorProcessor, Mockito.times(1))
                .react(Mockito.any());
    }
}
