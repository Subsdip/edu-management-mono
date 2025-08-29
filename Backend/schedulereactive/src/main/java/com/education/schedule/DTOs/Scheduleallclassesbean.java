package com.education.schedule.DTOs;

import java.util.List;

public class Scheduleallclassesbean {
    private String date;
    private String slotTime;
    private Long classId;
    private String classStatus;
    private String courseName;
    private String facultyName;
    private List<Long> studentIds;

    public Scheduleallclassesbean() {
    }

    public Scheduleallclassesbean(String date, String slotTime, Long classId, String classStatus, String courseName,
            String facultyName, List<Long> studentIds) {
        this.date = date;
        this.slotTime = slotTime;
        this.classId = classId;
        this.classStatus = classStatus;
        this.courseName = courseName;
        this.facultyName = facultyName;
        this.studentIds = studentIds;
    }
    
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public String getSlotTime() {
        return slotTime;
    }
    public void setSlotTime(String slotTime) {
        this.slotTime = slotTime;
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
    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public String getFacultyName() {
        return facultyName;
    }
    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }
    public List<Long> getStudentIds() {
        return studentIds;
    }
    public void setStudentIds(List<Long> studentIds) {
        this.studentIds = studentIds;
    }

}
