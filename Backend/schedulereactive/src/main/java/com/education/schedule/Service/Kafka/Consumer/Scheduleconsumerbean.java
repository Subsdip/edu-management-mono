package com.education.schedule.Service.Kafka.Consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


public class Scheduleconsumerbean implements Scheduleconsumerinterface{

    @Override
    @KafkaListener(topics = "email", groupId = "demo-group-schedule")
    public void consume(String message) {
       System.out.println("Schedule Bean: "+message);
    }

}
