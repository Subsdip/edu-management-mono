package com.education.mentor.Service;

import java.util.List;
import com.education.mentor.Model.Mentorentitybean;

public interface Mentorserviceinterfacebean {
    public Mentorentitybean addFaculty(Mentorentitybean mentorentitybean);
    public List<Mentorentitybean> getAllFaculties();
    public List<Mentorentitybean> getFaculty(Long courseId, String Date, String time);
    public void removeFaculty(Long id);
    public Mentorentitybean updateFaculty(Long id, Mentorentitybean mentorentitybean);
    public String getFacultyName(Long id);
    public List<Long> getCoursesFaculties(Long courseId);
}
