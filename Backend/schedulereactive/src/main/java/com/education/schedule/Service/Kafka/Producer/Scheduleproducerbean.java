package com.education.schedule.Service.Kafka.Producer;

import java.util.LinkedHashMap;
import java.util.List;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class Scheduleproducerbean implements Scheduleproducerinterface{

    private final KafkaTemplate<String, Object> Kafkatemplate;

    public Scheduleproducerbean(KafkaTemplate<String, Object> kafkatemplate) {
        this.Kafkatemplate = kafkatemplate;
    }

    @Override
    public void produceScheduleEmail(List<LinkedHashMap<String, String>> studentsList) {
        Kafkatemplate.send("schedule-email", studentsList);
    }

    @Override
    public void produceCourseCompletionEmail(List<LinkedHashMap<String, String>> studentsList) {
        Kafkatemplate.send("course-completion-email", studentsList);
    }
}
