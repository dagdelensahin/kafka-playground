package com.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.entity.MessageRequest;

@Service
public class MessageService {

    private KafkaTemplate<String, String> kafkaTemplate;

    public MessageService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

  
    public void publish(MessageRequest message) {
        kafkaTemplate.send("test-topic", message.getMessage());
    }

     public void publishMultiple(MessageRequest message, int count) {
        for (int i = 0; i < count; i++) {
            kafkaTemplate.send("test-topic", message.getMessage() + " - " + (i + 1));
        }
    }

    public void publishMultiple(MessageRequest message, String topicName, int count) {
        for (int i = 0; i < count; i++) {
            kafkaTemplate.send(topicName, message.getMessage() + " - " + (i + 1));
        }
   }
}
