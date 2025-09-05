package com.rmq.SpringBoot_RabbitMQ_Project.controller;

import com.rmq.SpringBoot_RabbitMQ_Project.dto.User;
import com.rmq.SpringBoot_RabbitMQ_Project.producer.RabbitMQJsonProducer;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class JsonMessageController{

    private RabbitMQJsonProducer producer;

    public JsonMessageController(RabbitMQJsonProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> sendJsonMessage(@RequestBody User user){
        producer.sendJsonMessage(user);
        return ResponseEntity.ok("Json message sent successfully!!...");
    }

}
