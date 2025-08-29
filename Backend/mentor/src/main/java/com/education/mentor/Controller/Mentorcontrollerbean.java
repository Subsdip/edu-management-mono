package com.education.mentor.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import com.education.mentor.DTOs.Mentorapiresponsebean;
import com.education.mentor.Model.Mentorentitybean;
import com.education.mentor.Service.Mentorserviceinterfacebean;

@CrossOrigin("*")
@RestController
@RequestMapping("/mentor")
public class Mentorcontrollerbean {

    private Mentorserviceinterfacebean mentorserviceinterfacebean;

    public Mentorcontrollerbean(Mentorserviceinterfacebean mentorserviceinterfacebean){
        this.mentorserviceinterfacebean = mentorserviceinterfacebean;
    }
    
    @GetMapping("/ping")
    public String pingController(){
        return "Pinged";
    }

    @PostMapping("/addFaculty")
    public ResponseEntity<Mentorapiresponsebean<?>> addCourse(@RequestBody Mentorentitybean mentorentitybean){
        return new ResponseEntity<Mentorapiresponsebean<?>>(Mentorapiresponsebean.success(mentorserviceinterfacebean.addFaculty(mentorentitybean), "Faculty added Successfully!"), HttpStatus.CREATED);
    }

    @GetMapping("/getFaculties")
    public ResponseEntity<Mentorapiresponsebean<?>> getAllFaculties(){
        return new ResponseEntity<Mentorapiresponsebean<?>>(Mentorapiresponsebean.success(mentorserviceinterfacebean.getAllFaculties(), "List of all the Faculties!"), HttpStatus.OK);
    }

    @GetMapping("/getFaculty")
    public ResponseEntity<Mentorapiresponsebean<?>> getFaculty(@RequestParam("courseId") Long courseId, @RequestParam("scheduledDate") String scheduledDate,@RequestParam("timeSlot") String timeSlot){
        if(mentorserviceinterfacebean.getFaculty(courseId, scheduledDate, timeSlot).isEmpty()){
            return new ResponseEntity<Mentorapiresponsebean<?>>(Mentorapiresponsebean.error("", "No Faculties for the Course!"), HttpStatus.OK);
        }
        return new ResponseEntity<Mentorapiresponsebean<?>>(Mentorapiresponsebean.success(mentorserviceinterfacebean.getFaculty(courseId, scheduledDate, timeSlot), "Requested Faculties for the Course!"), HttpStatus.OK);
    }

    @DeleteMapping("/removeFaculty/{id}")
    public ResponseEntity<Mentorapiresponsebean<?>> removeFaculty(@PathVariable Long id){
        mentorserviceinterfacebean.removeFaculty(id);
        return new ResponseEntity<Mentorapiresponsebean<?>>(Mentorapiresponsebean.success("Faculty removed Successfully!", "Success"), HttpStatus.OK);
    }

    @PutMapping("/updateFaculty/{id}")
    public ResponseEntity<Mentorapiresponsebean<?>> updateFaculty(@PathVariable Long id, @RequestBody Mentorentitybean mentorentitybean){
        return new ResponseEntity<Mentorapiresponsebean<?>>(Mentorapiresponsebean.success(mentorserviceinterfacebean.updateFaculty(id, mentorentitybean), "Faculty updated Successfully!"), HttpStatus.OK);
    }

    @GetMapping("/getFacultyName/{id}")
    public String getFacultyName(@PathVariable Long id){
        return mentorserviceinterfacebean.getFacultyName(id);
    }
}
