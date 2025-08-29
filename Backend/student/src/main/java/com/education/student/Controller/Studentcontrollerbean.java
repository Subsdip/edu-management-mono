package com.education.student.Controller;

import java.util.List;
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
import com.education.student.DTOs.Studentapiresponsebean;
import com.education.student.Model.Studententitybean;
import com.education.student.Service.Studentserviceinterfacebean;

@CrossOrigin("*")
@RestController
@RequestMapping("/student")
public class Studentcontrollerbean {

    private Studentserviceinterfacebean studentserviceinterfacebean;

    public Studentcontrollerbean(Studentserviceinterfacebean studentserviceinterfacebean){
        this.studentserviceinterfacebean = studentserviceinterfacebean;
    }
    
    @GetMapping("/ping")
    public String pingController(){
        return "Pinged";
    }

    @PostMapping("/addStudent")
    public ResponseEntity<Studentapiresponsebean<?>> addCourse(@RequestBody Studententitybean studententitybean){
        return new ResponseEntity<Studentapiresponsebean<?>>(Studentapiresponsebean.success(studentserviceinterfacebean.addStudent(studententitybean), "Student added Successfully!"), HttpStatus.CREATED);
    }

    @GetMapping("/getStudents")
    public ResponseEntity<Studentapiresponsebean<?>> getAllStudents(){
        return new ResponseEntity<Studentapiresponsebean<?>>(Studentapiresponsebean.success(studentserviceinterfacebean.getAllStudents(), "List of all the Students!"), HttpStatus.OK);
    }

    @DeleteMapping("/removeStudent/{id}")
    public ResponseEntity<Studentapiresponsebean<?>> removeFaculty(@PathVariable Long id){
        studentserviceinterfacebean.removeStudent(id);
        return new ResponseEntity<Studentapiresponsebean<?>>(Studentapiresponsebean.success("Student removed Successfully!", "Success"), HttpStatus.OK);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<Studentapiresponsebean<?>> updateFaculty(@PathVariable Long id, @RequestBody Studententitybean studententitybean){
        return new ResponseEntity<Studentapiresponsebean<?>>(Studentapiresponsebean.success(studentserviceinterfacebean.updateStudent(id, studententitybean), "Student updated Successfully!"), HttpStatus.OK);
    }

    @GetMapping("/getStudents/{ids}")
    public ResponseEntity<Studentapiresponsebean<?>> getAllAvailableStudents(@PathVariable List<Long> ids){
        return new ResponseEntity<Studentapiresponsebean<?>>(Studentapiresponsebean.success(studentserviceinterfacebean.getAllStudentsAvailable(ids), "List of all the Available Students!"), HttpStatus.OK);
    }

    @GetMapping("/getStudentsNames/{ids}")
    public List<String> getAllStudentNames(@PathVariable List<Long> ids){
        return studentserviceinterfacebean.getAllStudentNames(ids);
    }

    @GetMapping("/getStudentsNamesIds/{ids}")
    public ResponseEntity<Studentapiresponsebean<?>> getAllStudentNamesIds(@PathVariable List<Long> ids){
        return new ResponseEntity<Studentapiresponsebean<?>>(Studentapiresponsebean.success(studentserviceinterfacebean.getAllStudentNamesIds(ids), "List of all the Available Students with Ids!"), HttpStatus.OK);
    }

    @GetMapping("/getStudent/{id}")
    public ResponseEntity<Studentapiresponsebean<?>> getStudent(@PathVariable Long id){
        return new ResponseEntity<Studentapiresponsebean<?>>(Studentapiresponsebean.success(studentserviceinterfacebean.getStudentEmail(id), "Here is the Student!"), HttpStatus.OK);
    }
}
