package com.education.schedule.Controller;


import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.education.schedule.DTOs.Scheduleapiresponsebean;
import com.education.schedule.DTOs.Scheduleentitydtobean;
import com.education.schedule.DTOs.Schedulestudentscorebean;
import com.education.schedule.DTOs.Studentsharedcourseupdatebean;
import com.education.schedule.Model.Scheduleentitybean;
import com.education.schedule.Service.Scheduleserviceinterfacebean;

import reactor.core.publisher.Mono;

@CrossOrigin("*")
@RestController
@RequestMapping("/class")
public class Schedulecontrollerbean {

    private Scheduleserviceinterfacebean scheduleserviceinterfacebean;
    private SimpMessagingTemplate simpMessagingTemplate;

    public Schedulecontrollerbean(Scheduleserviceinterfacebean scheduleserviceinterfacebean, SimpMessagingTemplate simpMessagingTemplate){
        this.scheduleserviceinterfacebean = scheduleserviceinterfacebean;
        this.simpMessagingTemplate = simpMessagingTemplate;
    }
    
    @GetMapping("/ping")
    public String pingController(){
        return "Pinged";
    }

    @PostMapping("/scheduleclass")
    public Mono<ResponseEntity<Scheduleapiresponsebean<?>>> ScheduleClass(@RequestBody Scheduleentitydtobean scheduleentitydtobean){
        return scheduleserviceinterfacebean.ScheduleClass(scheduleentitydtobean)
                .map(bean -> ResponseEntity.ok(
                            Scheduleapiresponsebean.success(bean, "Class scheduled successfully!!!"))
                );
    }

    @GetMapping("/getClasses")
    public ResponseEntity<Scheduleapiresponsebean<?>> getAllClasses(){
        return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.success(scheduleserviceinterfacebean.getAllClasses(), "List of all the Classes!"), HttpStatus.OK);
    }

    @DeleteMapping("/deleteCourse/{id}")
    public ResponseEntity<Scheduleapiresponsebean<?>> removeClass(@PathVariable Long id){
        scheduleserviceinterfacebean.removeClass(id);
        return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.success("Course deleted Successfully!", "Success"), HttpStatus.OK);
    }

    @PutMapping("/updateCourse/{id}")
    public ResponseEntity<Scheduleapiresponsebean<?>> updateClass(@PathVariable Long id, @RequestBody Scheduleentitybean scheduleentitybean){
        return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.success(scheduleserviceinterfacebean.updateClass(id, scheduleentitybean), "Course updated Successfully!"), HttpStatus.OK);
    }

    @GetMapping("/getAvailableStudents")
    public Mono<List<Long>> getAllAvailableStudents(@RequestParam("scheduledDate") String scheduledDate,@RequestParam("timeSlot") String timeSlot) {
        return scheduleserviceinterfacebean.getAllAvailableStudents(scheduledDate, timeSlot);   
    }

    @GetMapping("/getClass/{id}")
    public Mono<ResponseEntity<Scheduleapiresponsebean<?>>> getClass(@PathVariable Long id){
        return scheduleserviceinterfacebean.getClass(id)
                .map(bean -> ResponseEntity.ok(
                    Scheduleapiresponsebean.success(bean, "Below is the class detail!!")
                ));
    }

    @PostMapping("/updateClassScoreStudent")
    public Mono<ResponseEntity<Scheduleapiresponsebean<?>>> updateClassScore(@RequestBody Schedulestudentscorebean schedulestudentscorebean){
        return scheduleserviceinterfacebean.updateClassScore(schedulestudentscorebean)
                .map(list -> ResponseEntity.ok(Scheduleapiresponsebean.success(list, "Class score status Updated Successfully!!!")));
    }

    @GetMapping("/checkFacultyAvailability")
    public Mono<ResponseEntity<Scheduleapiresponsebean<?>>> checkFacultyAvailabiltiy(@RequestParam("facultyId") Long facultyId, @RequestParam("scheduledDate") String scheduledDate,@RequestParam("timeSlot") String timeSlot){
        
        return scheduleserviceinterfacebean.checkFacultyAvailability(facultyId, scheduledDate, timeSlot)
                    .map(isAvailable -> ResponseEntity.ok(
                            Scheduleapiresponsebean.success(isAvailable, "The Class and Students score are updated!")
                    ));

    }

    @PostMapping("/sendMail/{id}")
    public Mono<ResponseEntity<Scheduleapiresponsebean<?>>> sendEmail(@PathVariable Long id, @RequestBody List<Studentsharedcourseupdatebean> studentsharedcourseupdatebean){
        
        return scheduleserviceinterfacebean.sendEmail(id, studentsharedcourseupdatebean)
                .map(success -> {
                    String status = "N";
                    if("Y".equals(success.get(true))){
                        status = "Y";
                    }

                    //simpMessagingTemplate.convertAndSend("/topic/mail-status", status);

                    return ResponseEntity.ok(Scheduleapiresponsebean.success(status));
                });
    }

    @GetMapping("/getAllClassesDateTime")
    public Mono<ResponseEntity<Scheduleapiresponsebean<?>>> getAllClassesDateAndTimeSlot(@RequestParam(name = "date", required = false) String date, @RequestParam(name = "timeSlot", required = false) String timeSlot){
        
        return scheduleserviceinterfacebean.searchAllClasses(date, timeSlot)
                    .map(isAvailable -> ResponseEntity.ok(
                            Scheduleapiresponsebean.success(isAvailable, "The requested Classes!")
                    ));
    }

    @PostMapping("/sendClassScheduleMail")
    public Mono<ResponseEntity<Scheduleapiresponsebean<?>>> sendClassScheduleMail(@RequestParam(name = "date") String date, @RequestParam(name = "timeSlot") String timeSlot, @RequestBody List<Studentsharedcourseupdatebean> students){
        
        return scheduleserviceinterfacebean.sendEmailSchedule(date, timeSlot, students)
                    .map(isAvailable -> {
                        String status = "N";
                        if("Y".equals(isAvailable.get(true))){
                            status = "Y";
                        }
                        System.out.println(status);
                        //simpMessagingTemplate.convertAndSend("/topic/mail-status", status);

                        return ResponseEntity.ok(
                            Scheduleapiresponsebean.success(isAvailable, "Class Scheduled Mail send successfully!"));
                    });
    }


}
