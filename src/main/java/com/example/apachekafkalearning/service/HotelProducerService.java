package com.example.apachekafkalearning.service;

import com.example.apachekafkalearning.model.Hotel;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class HotelProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private String TOPIC = "hotel-topic";

    private final String TOPIC_PAYMENT = "payment-topic";

    HotelProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendHotel(Object hotel) {
        System.out.println("Sending hotel to Kafka"+" "+hotel);
        kafkaTemplate.send(TOPIC, hotel);
    }

    public void sendPayment(Object payment) {
        System.out.println("Sending payment to Kafka"+" "+payment);
        kafkaTemplate.send(TOPIC, payment);
    }


}
