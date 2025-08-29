package com.education.student.Service;

import java.util.List;
import com.education.student.DTOs.Studentsharedbean;
import com.education.student.Model.Studententitybean;

public interface Studentserviceinterfacebean {
    public Studententitybean addStudent(Studententitybean studententitybean);
    public List<Studententitybean> getAllStudents();
    public void removeStudent(Long id);
    public Studententitybean updateStudent(Long id, Studententitybean studententitybean);
    public Studententitybean getStudentEmail(Long id);
    public List<Long> getAllStudentsAvailable(List<Long> ids);
    public List<String> getAllStudentNames(List<Long> ids);
    public List<Studentsharedbean> getAllStudentNamesIds(List<Long> ids);
}
