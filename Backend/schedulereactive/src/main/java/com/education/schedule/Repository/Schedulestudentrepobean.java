package com.education.schedule.Repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import com.education.schedule.Model.Scheduleentitystudentbean;

import reactor.core.publisher.Flux;

public interface Schedulestudentrepobean extends ReactiveCrudRepository<Scheduleentitystudentbean,Long>{
    Flux<Scheduleentitystudentbean> findByClassId(Long classId);
}
