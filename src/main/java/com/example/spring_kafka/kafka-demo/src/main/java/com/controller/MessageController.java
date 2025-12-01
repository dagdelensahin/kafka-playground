package com.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.MessageRequest;
import com.service.MessageService;

@RestController
@RequestMapping("/api/v1/kafka-fundamental")
public class MessageController {
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    MessageService messageService;

    @PostMapping("/send-message")
    public ResponseEntity<Object> publish(@RequestBody MessageRequest request) {
        messageService.publish(request);

        return ResponseEntity.ok("Message sent");
    }

    @PostMapping("/send-message-multiple/{topicName}/{count}")
    public ResponseEntity<Object> publishAll(@RequestBody MessageRequest request, @PathVariable Integer count, @PathVariable String topicName) {
        messageService.publishMultiple(request, topicName, count);

        return ResponseEntity.ok("Message sent");
    }
}
