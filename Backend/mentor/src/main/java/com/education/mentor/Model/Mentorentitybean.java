package com.education.mentor.Model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "t_mentor", schema = "edu_mentor")
public class Mentorentitybean {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "e_mentor_id")
    private Long mentorId;

    @Column(name = "e_mentor_name")
    private String mentorName;
    
    @Column(name = "e_mentor_course_id")
    private Long mentorCourseId;

    public Mentorentitybean(){}

    public Long getMentorId() {
        return mentorId;
    }

    public String getMentorName() {
        return mentorName;
    }

    public void setMentorName(String mentorName) {
        this.mentorName = mentorName;
    }

    public Long getMentorCourseId() {
        return mentorCourseId;
    }

    public void setMentorCourseId(Long mentorCourseId) {
        this.mentorCourseId = mentorCourseId;
    }
    
}
