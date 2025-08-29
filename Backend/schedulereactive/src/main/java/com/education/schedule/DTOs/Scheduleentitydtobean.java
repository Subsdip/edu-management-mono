package com.education.schedule.DTOs;


import java.util.List;

public class Scheduleentitydtobean {
    
    private String slotDate;

    private String timeSlot;

    private Long classCourseId;

    private Long classFacultyId;

    private List<Long> classStudentId; 

    private String classStatus;

    public Scheduleentitydtobean() {
    }

    public Scheduleentitydtobean(String slotDate, String timeSlot, Long classCourseId, Long classFacultyId, List<Long> classStudentId,
            String classStatus) {
        this.slotDate = slotDate;
        this.timeSlot = timeSlot;
        this.classCourseId = classCourseId;
        this.classFacultyId = classFacultyId;
        this.classStudentId = classStudentId;
        this.classStatus = classStatus;
    }

    

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public Long getClassCourseId() {
        return classCourseId;
    }

    public void setClassCourseId(Long classCourseId) {
        this.classCourseId = classCourseId;
    }

    public Long getClassFacultyId() {
        return classFacultyId;
    }

    public void setClassFacultyId(Long classFacultyId) {
        this.classFacultyId = classFacultyId;
    }

    public List<Long> getClassStudentId() {
        return classStudentId;
    }

    public void setClassStudentId(List<Long> classStudentId) {
        this.classStudentId = classStudentId;
    }

    public String getClassStatus() {
        return classStatus;
    }

    public void setClassStatus(String classStatus) {
        this.classStatus = classStatus;
    }

    public String getSlotDate() {
        return slotDate;
    }

    public void setSlotDate(String slotDate) {
        this.slotDate = slotDate;
    }

    
}
