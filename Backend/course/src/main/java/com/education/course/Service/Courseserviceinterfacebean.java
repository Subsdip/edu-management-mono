package com.education.course.Service;

import java.util.List;
import com.education.course.Model.Courseentitybean;

public interface Courseserviceinterfacebean {
    public Courseentitybean addCourse(Courseentitybean courseentitybean);
    public List<Courseentitybean> getAllCourses();
    public void deleteCourse(Long id);
    public Courseentitybean updateCourse(Long id, Courseentitybean courseentitybean);
    public String getCourseName(Long id);
}
