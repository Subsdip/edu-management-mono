package com.education.course.Model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "t_course", schema = "edu_course")
public class Courseentitybean {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "e_course_id")
    private Long courseId;

    @Column(name = "e_course_name")
    private String courseName;

    @Column(name = "e_course_desc")
    private String courseDesc;

    @Column(name = "e_course_fee")
    private Double courseFee;
    
    @Column(name = "e_course_duration")
    private String courseDuration;

    public Courseentitybean(){}

    public Courseentitybean(String courseName, String courseDesc, Double courseFee, String courseDuration) {
        this.courseName = courseName;
        this.courseDesc = courseDesc;
        this.courseFee = courseFee;
        this.courseDuration = courseDuration;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseDesc() {
        return courseDesc;
    }

    public void setCourseDesc(String courseDesc) {
        this.courseDesc = courseDesc;
    }

    public Double getCourseFee() {
        return courseFee;
    }

    public void setCourseFee(Double courseFee) {
        this.courseFee = courseFee;
    }

    public String getCourseDuration() {
        return courseDuration;
    }

    public void setCourseDuration(String courseDuration) {
        this.courseDuration = courseDuration;
    }

    public Long getId() {
        return courseId;
    }
    
}
