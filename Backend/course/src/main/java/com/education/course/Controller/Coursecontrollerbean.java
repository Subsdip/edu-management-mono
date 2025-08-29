package com.education.course.Controller;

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
import org.springframework.web.bind.annotation.RestController;
import com.education.course.DTOs.Courseapiresponsebean;
import com.education.course.Model.Courseentitybean;
import com.education.course.Service.Courseserviceinterfacebean;

@CrossOrigin("*")
@RestController
@RequestMapping("/course")
public class Coursecontrollerbean {

    private Courseserviceinterfacebean courseserviceinterfacebean;

    public Coursecontrollerbean(Courseserviceinterfacebean courseserviceinterfacebean){
        this.courseserviceinterfacebean = courseserviceinterfacebean;
    }
    
    @GetMapping("/ping")
    public String pingController(){
        return "Pinged";
    }

    @PostMapping("/addCourse")
    public ResponseEntity<Courseapiresponsebean<?>> addCourse(@RequestBody Courseentitybean courseentitybean){
        return new ResponseEntity<Courseapiresponsebean<?>>(Courseapiresponsebean.success(courseserviceinterfacebean.addCourse(courseentitybean), "Course added Successfully!"), HttpStatus.CREATED);
    }

    @GetMapping("/getCourses")
    public ResponseEntity<Courseapiresponsebean<?>> getAllCourses(){
        return new ResponseEntity<Courseapiresponsebean<?>>(Courseapiresponsebean.success(courseserviceinterfacebean.getAllCourses(), "List of all the Courses!"), HttpStatus.OK);
    }

    @DeleteMapping("/deleteCourse/{id}")
    public ResponseEntity<Courseapiresponsebean<?>> deleteCourse(@PathVariable Long id){
        courseserviceinterfacebean.deleteCourse(id);
        return new ResponseEntity<Courseapiresponsebean<?>>(Courseapiresponsebean.success("Course deleted Successfully!", "Success"), HttpStatus.OK);
    }

    @PutMapping("/updateCourse/{id}")
    public ResponseEntity<Courseapiresponsebean<?>> updateCourse(@PathVariable Long id, @RequestBody Courseentitybean courseentitybean){
        return new ResponseEntity<Courseapiresponsebean<?>>(Courseapiresponsebean.success(courseserviceinterfacebean.updateCourse(id, courseentitybean), "Course updated Successfully!"), HttpStatus.OK);
    }

    @GetMapping("/getCourseName/{id}")
    public String getCourseName(@PathVariable Long id){
        return courseserviceinterfacebean.getCourseName(id);
    }

}
