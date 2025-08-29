package com.education.schedule.DTOs;

import java.sql.Date;

public class scheduleligiblestudentsbean {
    
    private Date date;
    private String timeSlot;
    private Long courseId;
    private Long facultyId;

    public scheduleligiblestudentsbean(){}

    public scheduleligiblestudentsbean(Date date, String timeSlot, Long courseId, Long facultyId) {
        this.date = date;
        this.timeSlot = timeSlot;
        this.courseId = courseId;
        this.facultyId = facultyId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public Long getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(Long facultyId) {
        this.facultyId = facultyId;
    }

    
}
