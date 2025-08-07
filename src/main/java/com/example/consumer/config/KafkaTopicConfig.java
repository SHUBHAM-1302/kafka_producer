package com.example.consumer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
    public static String topicname ="javaguides";
    @Bean
    public NewTopic javaguidesTopic(){
      //  TopicBuilder.name("javaguides").partitions(10).build();
        return TopicBuilder.name(topicname).build();
    }
}
