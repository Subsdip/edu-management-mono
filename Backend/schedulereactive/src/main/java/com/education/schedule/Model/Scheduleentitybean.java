package com.education.schedule.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.*;

@Table(name = "t_class", schema = "edu_class")
public class Scheduleentitybean {

    @Id
    @Column("e_class_id")
    private Long classId;

    @Column("e_class_date")
    private String slotDate;

    @Column("e_class_time_slot")
    private String timeSlot;

    @Column("e_class_course_id")
    private Long classCourseId;

    @Column("e_class_faculty_id")
    private Long classFacultyId;

    @Column("e_class_status")
    private String classStatus;

    public Scheduleentitybean(){}

    public Scheduleentitybean(String slotDate, String timeSlot, Long classCourseId, Long classFacultyId,
            String classStatus) {
        this.slotDate = slotDate;
        this.timeSlot = timeSlot;
        this.classCourseId = classCourseId;
        this.classFacultyId = classFacultyId;
        this.classStatus = classStatus;
    }

    public Long getClassId() {
        return classId;
    }

    public String getSlotDate() {
        return slotDate;
    }

    public void setSlotDate(String slotDate) {
        this.slotDate = slotDate;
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

    public String getClassStatus() {
        return classStatus;
    }

    public void setClassStatus(String classStatus) {
        this.classStatus = classStatus;
    }

}
