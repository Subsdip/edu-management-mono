package com.education.student.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.education.student.DTOs.Studentsharedbean;
import com.education.student.Model.Studententitybean;
import com.education.student.Repository.Querybean;
import com.education.student.Repository.Studentrepobean;

@Service
public class Studentservicebean implements Studentserviceinterfacebean{

    private final Studentrepobean studentrepobean;
    private Querybean querybean;

    public Studentservicebean(Studentrepobean studentrepobean, Querybean querybean){
        this.studentrepobean = studentrepobean;
        this.querybean = querybean;
    }

    @Override
    public Studententitybean addStudent(Studententitybean studententitybean) {
        try {
            studententitybean.setStudentFirstName(studententitybean.getStudentFirstName().toLowerCase());
            studententitybean.setStudentLastName(studententitybean.getStudentLastName().toLowerCase());
            return studentrepobean.save(studententitybean);
        } catch (Exception e) {
            throw new RuntimeException("Error while adding a Student!");
        }
    }

    @Override
    public List<Studententitybean> getAllStudents() {
        try {
            return studentrepobean.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error while getting all Students!");
        }
    }

    @Override
    public void removeStudent(Long id) {
        try {
            studentrepobean.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error while deleting the requested Student!");
        }
    }

    @Override
    public Studententitybean updateStudent(Long id, Studententitybean studententitybean) {

        return studentrepobean.findById(id)
        .map(data -> {
            data.setStudentFirstName(studententitybean.getStudentFirstName());
            data.setStudentLastName(studententitybean.getStudentLastName());
            return studentrepobean.save(data);
        })
        .orElseThrow(() -> new RuntimeException("Error while updating the Student!"));
    }

    @Override
    public List<Long> getAllStudentsAvailable(List<Long> ids) {
        try {
            return querybean.getScheduledStudents(ids);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Unimplemented method 'getAllStudentsAvailable'");
        }
        
    }

    @Override
    public List<String> getAllStudentNames(List<Long> ids) {
        try {
            return querybean.getAllStudentNames(ids);
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch all students names!!!");
        }
    }

    @Override
    public List<Studentsharedbean> getAllStudentNamesIds(List<Long> ids) {
        try {
            return querybean.getAllStudentNamesIds(ids);
        } catch (Exception e) {
            throw new UnsupportedOperationException("Unimplemented method 'getAllStudentNamesIds'");
        }
        
    }

    @Override
    public Studententitybean getStudentEmail(Long id) {
        try {
            return studentrepobean.findById(id).get();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch Student!!!");
        }
    }
    
}
