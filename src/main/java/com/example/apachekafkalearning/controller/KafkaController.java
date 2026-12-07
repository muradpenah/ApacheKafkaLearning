package com.example.apachekafkalearning.controller;

import com.example.apachekafkalearning.model.Hotel;
import com.example.apachekafkalearning.model.Payment;
import com.example.apachekafkalearning.service.HotelConsumerService;
import com.example.apachekafkalearning.service.HotelProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {
    private final HotelProducerService hotelProducerService;
    public KafkaController(HotelProducerService hotelProducerService) {
        this.hotelProducerService = hotelProducerService;
    }

    @PostMapping("/hotel")
    public ResponseEntity<String> post(@RequestBody Hotel hotel ) {
        hotelProducerService.sendHotel(hotel);
        return ResponseEntity.status(HttpStatus.CREATED).body("Hotel sent to Kafka");
    }

    @PostMapping("/payment")
    public ResponseEntity<String> post(@RequestBody Payment payment) {
        hotelProducerService.sendPayment(payment);
        return ResponseEntity.status(HttpStatus.CREATED).body("Payment sent to Kafka");
    }

}
