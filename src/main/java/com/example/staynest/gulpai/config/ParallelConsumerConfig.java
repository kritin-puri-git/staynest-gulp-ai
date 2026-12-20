package com.example.staynest.gulpai.config;

import bz.stub.parallelconsumer.ParallelConsumerOptions;
import bz.stub.parallelconsumer.reactor.ReactorProcessor;
import org.apache.kafka.clients.consumer.Consumer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.ConsumerFactory;

@Configuration
public class ParallelConsumerConfig {

    private final ConsumerFactory<String, String> consumerFactory;

    private final String CLASS_NAME = this.getClass().getSimpleName();

    public ParallelConsumerConfig(
            ConsumerFactory<String, String> consumerFactory

    ){
        this.consumerFactory = consumerFactory;
    }

    private Consumer<String, String> createConsumer(){

        return this.consumerFactory.createConsumer();
    }

    private ParallelConsumerOptions<String, String> createOptions(){

        return ParallelConsumerOptions.<String, String>builder()
                .consumer(this.createConsumer())
                .ordering(ParallelConsumerOptions.ProcessingOrder.UNORDERED)
                .maxConcurrency(50)
                .commitMode(ParallelConsumerOptions.CommitMode.PERIODIC_CONSUMER_ASYNCHRONOUS)
                .build();
    }

    @Bean(destroyMethod = "close")
    public ReactorProcessor<String, String> reactorProcessor(){
        return new ReactorProcessor<String, String>(this.createOptions());
    }

}