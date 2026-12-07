package com.example.apachekafkalearning.service;

import com.example.apachekafkalearning.model.Hotel;
import com.example.apachekafkalearning.model.Payment;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class HotelConsumerService {

    @KafkaListener(topics = "hotel-topic",groupId = "group1")
    public void consume(Hotel hotel) {
        System.out.println("-----------------------\n");
        System.out.println("Received hotel from Kafka"+" "+hotel+" "+hotel.getId()+" "+hotel.getName()+" "+hotel.getAddress());
        System.out.println("-----------------------\n");

    }

    @KafkaListener(topics = "hotel-topic",groupId = "group2")
    public void consumePayment(@Payload(required = false) Payment payment) {
        if(payment == null) {
            System.out.println("Payment is null");
            return;
        }
        System.out.println("-----------------------\n");
        System.out.println("Received payment from Kafka"+" "+payment+" "+payment.getId()+" "+payment.getName());
        System.out.println("-----------------------\n");
    }
}
