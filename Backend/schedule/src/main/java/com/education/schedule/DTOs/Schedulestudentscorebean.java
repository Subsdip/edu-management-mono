package com.education.schedule.DTOs;

import java.util.List;

public class Schedulestudentscorebean {
    
    private Long classId;

    private String classStatus;

    private List<Studentsharedcourseupdatebean> students;

    public Schedulestudentscorebean() {
    }

    public Schedulestudentscorebean(Long classId, String classStatus, List<Studentsharedcourseupdatebean> students) {
        this.classId = classId;
        this.classStatus = classStatus;
        this.students = students;
    }

    public Long getClassId() {
        return classId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

    public String getClassStatus() {
        return classStatus;
    }

    public void setClassStatus(String classStatus) {
        this.classStatus = classStatus;
    }

    public List<Studentsharedcourseupdatebean> getStudents() {
        return students;
    }

    public void setStudents(List<Studentsharedcourseupdatebean> students) {
        this.students = students;
    }

    
}
