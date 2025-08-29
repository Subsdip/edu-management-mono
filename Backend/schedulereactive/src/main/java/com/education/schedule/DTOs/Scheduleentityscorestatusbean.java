package com.education.schedule.DTOs;

public class Scheduleentityscorestatusbean {
    
    private Long studentId;

    private Integer score;

    private String status;

    private String mailSentStatus;

    public Scheduleentityscorestatusbean() {
    }

    public Scheduleentityscorestatusbean(Long studentId, Integer score, String status, String mailSentStatus) {
        this.studentId = studentId;
        this.score = score;
        this.status = status;
        this.mailSentStatus = mailSentStatus;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getMailSentStatus() {
        return mailSentStatus;
    }

    public void setMailSentStatus(String mailSentStatus) {
        this.mailSentStatus = mailSentStatus;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
}
