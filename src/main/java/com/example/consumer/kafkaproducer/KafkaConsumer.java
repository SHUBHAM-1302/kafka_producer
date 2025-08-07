package com.example.consumer.kafkaproducer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

//@Service
//public class KafkaConsumer {
//    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);
//
//    @KafkaListener(topics = "javaguides", groupId = "myGroup")
//    public void consumeMessage(String  m){
//       // LOGGER.info(String.format("Message recived -> %s",m));
//        LOGGER.info(String.format("Message recived -> %s",m));
//    }
//}

@Service
public class KafkaConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "javaguides", groupId = "a", concurrency="2")
    public void consume(String m){
        LOGGER.info("Message received → {}", m);
    }
}

