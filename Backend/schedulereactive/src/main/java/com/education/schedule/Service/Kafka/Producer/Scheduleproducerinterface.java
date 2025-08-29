package com.education.schedule.Service.Kafka.Producer;

import java.util.LinkedHashMap;
import java.util.List;

public interface Scheduleproducerinterface {
    public void produceScheduleEmail(List<LinkedHashMap<String, String>> studentsList);
    public void produceCourseCompletionEmail(List<LinkedHashMap<String, String>> studentsList);
}
