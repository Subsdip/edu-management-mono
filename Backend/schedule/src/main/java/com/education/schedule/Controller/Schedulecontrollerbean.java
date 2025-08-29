package com.education.schedule.Controller;


import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<Scheduleapiresponsebean<?>> ScheduleClass(@RequestBody Scheduleentitydtobean scheduleentitydtobean){
        return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.success(scheduleserviceinterfacebean.ScheduleClass(scheduleentitydtobean), "Class scheduled Successfully!"), HttpStatus.CREATED);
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
    public List<Long> getAllAvailableStudents(@RequestParam("scheduledDate") String scheduledDate,@RequestParam("timeSlot") String timeSlot) {
        try {
            return scheduleserviceinterfacebean.getAllAvailableStudents(scheduledDate, timeSlot);
        } catch (Exception e) {
            throw new RuntimeException("eeee");
        }
    }

     @GetMapping("/getClass/{id}")
    public ResponseEntity<Scheduleapiresponsebean<?>> getClass(@PathVariable Long id){
        return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.success(scheduleserviceinterfacebean.getClass(id), "The Class!"), HttpStatus.OK);
    }


    @PostMapping("/updateClassScoreStudent")
    public ResponseEntity<Scheduleapiresponsebean<?>> updateClassScore(@RequestBody Schedulestudentscorebean schedulestudentscorebean){
        return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.success(scheduleserviceinterfacebean.updateClassScore(schedulestudentscorebean), "The Class and Students score are updated!"), HttpStatus.OK);
    }

    @GetMapping("/checkFacultyAvailability")
    public ResponseEntity<Scheduleapiresponsebean<?>> checkFacultyAvailabiltiy(@RequestParam("facultyId") Long facultyId, @RequestParam("scheduledDate") String scheduledDate,@RequestParam("timeSlot") String timeSlot){
        return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.success(scheduleserviceinterfacebean.checkFacultyAvailability(facultyId, scheduledDate, timeSlot), "Below is the availability state!"), HttpStatus.OK);
    }


    @PostMapping("/sendMail/{id}")
    public ResponseEntity<Scheduleapiresponsebean<?>> sendEmail(@PathVariable Long id, @RequestBody List<Studentsharedcourseupdatebean> studentsharedcourseupdatebean){
         System.out.println("In mail controller");
        scheduleserviceinterfacebean.sendEmail(id, studentsharedcourseupdatebean).thenAccept(success -> {
            simpMessagingTemplate.convertAndSend("/topic/mail-status", 
            success.get(true) == "Y" ? "Y" : "N");
            });

            return new ResponseEntity<Scheduleapiresponsebean<?>>(Scheduleapiresponsebean.success("Mail Sending initiated!", "Below is the Mail Status!"), HttpStatus.OK);
    }
}
