package com.education.schedule.Model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "t_class_student", schema = "edu_class")
public class Scheduleentitystudentbean {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "e_student_scheduled_class_id")
    private Long classStudentId;

    @Column(name = "e_student_class_id")
    private Long classId;

    @Column(name = "e_student_class_course_id")
    private Long classCourseId;

    @Column(name = "e_student_class_booked_id")
    private Long classStudentBookedId;

    @Column(name = "e_student_class_booked_score")
    private Integer score;

    @Column(name = "e_student_class_booked_course_completion_status")
    private String status;

    @Column(name = "e_student_class_booked_course_completion_mail_sent_status")
    private String statusMailSent;

    public Scheduleentitystudentbean() {
    }

    public Scheduleentitystudentbean(Long classId, Long classCourseId, Long classStudentBookedId, Integer score, String status, String statusMailSent) {
        this.classId = classId;
        this.classCourseId = classCourseId;
        this.classStudentBookedId = classStudentBookedId;
        this.score = score;
        this.status = status;
        this.statusMailSent = statusMailSent;
    }

    public Long getClassId() {
        return classId;
    }

    public Integer getScore() {
        return score;
    }

    public String getStatusMailSent() {
        return statusMailSent;
    }

    public void setStatusMailSent(String statusMailSent) {
        this.statusMailSent = statusMailSent;
    }

    public Long getClassCourseId() {
        return classCourseId;
    }

    public void setClassCourseId(Long classCourseId) {
        this.classCourseId = classCourseId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Long getClassStudentBookedId() {
        return classStudentBookedId;
    }

    public void setClassStudentBookedId(Long classStudentBookedId) {
        this.classStudentBookedId = classStudentBookedId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

}
