package com.education.schedule.Repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import com.education.schedule.Model.Scheduleentitybean;
import reactor.core.publisher.Flux;

public interface Schedulerepobean extends ReactiveCrudRepository<Scheduleentitybean,Long>{
    Flux<Scheduleentitybean> findBySlotDateAndTimeSlot(String slotDate, String timeSlot);
    Flux<Scheduleentitybean> findBySlotDate(String slotDate);
    Flux<Scheduleentitybean> findByTimeSlot(String timeSlot);
}
