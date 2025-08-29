package com.education.schedule.DTOs;

public class Studentsharedcourseupdatebean {
    
    private Long id;

    private String email;

    private String firstName;

    private String lastName;

    private String courseName;

    private String facultyName;

    private Integer score;

    private String courseStatus;

    private String mailSentStatus;

    public Studentsharedcourseupdatebean() {
    }

    public Studentsharedcourseupdatebean(Long id, String email, String firstName, String lastName, String courseName,
            String facultyName, Integer score, String courseStatus, String mailSentStatus) {
        this.id = id;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.courseName = courseName;
        this.facultyName = facultyName;
        this.score = score;
        this.courseStatus = courseStatus;
        this.mailSentStatus = mailSentStatus;
    }

    public Long getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getMailSentStatus() {
        return mailSentStatus;
    }

    public void setMailSentStatus(String mailSentStatus) {
        this.mailSentStatus = mailSentStatus;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getCourseStatus() {
        return courseStatus;
    }

    public void setCourseStatus(String courseStatus) {
        this.courseStatus = courseStatus;
    }

    
}
