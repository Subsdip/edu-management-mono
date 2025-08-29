package com.education.course.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.education.course.Model.Courseentitybean;
import com.education.course.Repository.Courserepobean;

@Service
public class Courseservicebean implements Courseserviceinterfacebean{

    private final Courserepobean courserepobean;

    public Courseservicebean(Courserepobean courserepobean){
        this.courserepobean = courserepobean;
    }

    @Override
    public Courseentitybean addCourse(Courseentitybean courseentitybean) {
        try {
            courseentitybean.setCourseName(courseentitybean.getCourseName().toLowerCase());
            return courserepobean.save(courseentitybean);
        } catch (Exception e) {
            throw new RuntimeException("Error while adding a Course!");
        }
    }

    @Override
    public List<Courseentitybean> getAllCourses() {
        try {
            return courserepobean.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error while getting all Courses!");
        }
    }

    @Override
    public void deleteCourse(Long id) {
        try {
            courserepobean.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error while deleting the requested course!");
        }
    }

    @Override
    public Courseentitybean updateCourse(Long id, Courseentitybean courseentitybean) {

        return courserepobean.findById(id)
        .map(data -> {
            data.setCourseName(courseentitybean.getCourseName());
            data.setCourseDesc(courseentitybean.getCourseDesc());
            data.setCourseFee(courseentitybean.getCourseFee());
            data.setCourseDuration(courseentitybean.getCourseDuration());
            return courserepobean.save(data);
        })
        .orElseThrow(() -> new RuntimeException("Error while updating the Course!"));
    }

    @Override
    public String getCourseName(Long id) {
        Optional<Courseentitybean> cbean = null;
        try {
            cbean =  courserepobean.findById(id);
            return cbean.get().getCourseName();
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve the course!!!");
        }
    }
    
}
