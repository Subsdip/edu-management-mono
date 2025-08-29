    package com.education.schedule.DTOs;

    import java.util.List;

    public class Scheduleentityclassdtobean {
        
        private String slotDate;

        private String timeSlot;

        private String classCourseName;

        private String classFacultyName;

        private List<Studentsharedbean> classStudentName; 

        private List<Scheduleentityscorestatusbean> studentScoreStatus;

        private String status;

        public Scheduleentityclassdtobean() {
        }

        public Scheduleentityclassdtobean(String slotDate, String timeSlot, String classCourseName, String classFacultyName,
                List<Studentsharedbean> classStudentName, List<Scheduleentityscorestatusbean> studentScoreStatus, String status) {
            this.slotDate = slotDate;
            this.timeSlot = timeSlot;
            this.classCourseName = classCourseName;
            this.classFacultyName = classFacultyName;
            this.classStudentName = classStudentName;
            this.studentScoreStatus = studentScoreStatus;
            this.status = status;
        }

        public String getSlotDate() {
            return slotDate;
        }

        public void setSlotDate(String slotDate) {
            this.slotDate = slotDate;
        }

        public List<Studentsharedbean> getClassStudentName() {
            return classStudentName;
        }

        public void setClassStudentName(List<Studentsharedbean> classStudentName) {
            this.classStudentName = classStudentName;
        }

        public List<Scheduleentityscorestatusbean> getStudentScoreStatus() {
            return studentScoreStatus;
        }

        public void setStudentScoreStatus(List<Scheduleentityscorestatusbean> studentScoreStatus) {
            this.studentScoreStatus = studentScoreStatus;
        }

        public String getTimeSlot() {
            return timeSlot;
        }

        public void setTimeSlot(String timeSlot) {
            this.timeSlot = timeSlot;
        }

        public String getClassCourseName() {
            return classCourseName;
        }

        public void setClassCourseName(String classCourseName) {
            this.classCourseName = classCourseName;
        }

        public String getClassFacultyName() {
            return classFacultyName;
        }

        public void setClassFacultyName(String classFacultyName) {
            this.classFacultyName = classFacultyName;
        }

        public List<Studentsharedbean> getClassStudent() {
            return classStudentName;
        }

        public void setClassStudent(List<Studentsharedbean> classStudentName) {
            this.classStudentName = classStudentName;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        
    }
