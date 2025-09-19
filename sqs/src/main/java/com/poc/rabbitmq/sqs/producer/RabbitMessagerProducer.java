package com.poc.rabbitmq.sqs.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messages")
public class RabbitMessagerProducer {
    
    private final RabbitTemplate rabbitTemplate;

    public RabbitMessagerProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping
    public String sendMenesager(@RequestBody String message) {
        rabbitTemplate.convertAndSend("simpleQueue", message);
        return "Message sent to the RabbitMQ Successfully";
    }
}
