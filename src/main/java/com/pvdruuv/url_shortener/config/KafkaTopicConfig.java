package com.pvdruuv.url_shortener.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic urlAccessedTopic(){
        return new NewTopic("url-accessed", 1, (short) 1);
    }
}
