package com.education.email.Service;

import java.util.List;
import java.util.Map;

public interface Emailserviceinterfacebean {
    public String getMailBody(String studentName, String courseName, String facultyName, String date, String timeSlot);
    public void sendClassScheduleEmail(List<Map<String, Object>> messaged);
    public void sendCourseCompletionEmail(List<Map<String, Object>> messaged);
}
