package com.poc.rabbitmq.sqs.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitConsumer {
    
    @RabbitListener(queues = "simpleQueue")
    public void receiveMessage(String message) {
        System.out.println("Received Message: " + message);
    }
}
