package com.education.schedule.Service;

import java.util.List;
import java.util.Map;
import com.education.schedule.DTOs.Scheduleallclassesbean;
import com.education.schedule.DTOs.Scheduleentityclassdtobean;
import com.education.schedule.DTOs.Scheduleentitydtobean;
import com.education.schedule.DTOs.Schedulestudentscorebean;
import com.education.schedule.DTOs.Studentsharedcourseupdatebean;
import com.education.schedule.Model.Scheduleentitybean;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface Scheduleserviceinterfacebean {
    public Mono<Scheduleentitybean> ScheduleClass(Scheduleentitydtobean scheduleentitydtobean);
    public Flux<Scheduleentitybean> getAllClasses();
    public Mono<Void> removeClass(Long id);
    public Mono<Scheduleentitybean> updateClass(Long id, Scheduleentitybean scheduleentitybean);
    public Mono<List<Long>> getAllAvailableStudents(String scheduledDate, String timeSlot);
    public Mono<Scheduleentityclassdtobean> getClass(Long id);
    public Mono<List<Studentsharedcourseupdatebean>> updateClassScore(Schedulestudentscorebean schedulestudentscorebean);
    public Mono<Map<Boolean, String>> sendEmailSchedule(String date, String timeSlot, List<Studentsharedcourseupdatebean> students) ;
    public Mono<Map<Boolean, String>> sendEmail(Long classId, List<Studentsharedcourseupdatebean> studentsharedcourseupdatebeans);
    public Mono<Boolean> checkFacultyAvailability(Long facultyId, String Date, String time);
    public Mono<List<Scheduleallclassesbean>> searchAllClasses(String date, String timeSlot);
}
