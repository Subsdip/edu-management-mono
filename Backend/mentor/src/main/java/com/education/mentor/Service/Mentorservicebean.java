package com.education.mentor.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.education.mentor.DTOs.Mentorapiresponsebean;
import com.education.mentor.Model.Mentorentitybean;
import com.education.mentor.Repository.Mentorrepobean;

@Service
public class Mentorservicebean implements Mentorserviceinterfacebean{

    private final Mentorrepobean mentorrepobean;
    private WebClient webclient;

    public Mentorservicebean(Mentorrepobean mentorrepobean, WebClient webclient){
        this.mentorrepobean = mentorrepobean;
        this.webclient = webclient;
    }

    @Override
    public Mentorentitybean addFaculty(Mentorentitybean mentorentitybean) {
        try {
            mentorentitybean.setMentorName(mentorentitybean.getMentorName().toLowerCase());
            return mentorrepobean.save(mentorentitybean);
        } catch (Exception e) {
            throw new RuntimeException("Error while adding a Faculty!");
        }
    }

    @Override
    public List<Mentorentitybean> getAllFaculties() {
        try {
            return mentorrepobean.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error while getting all Faculties!");
        }
    }

    @Override
    public void removeFaculty(Long id) {
        try {
            mentorrepobean.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error while removing the requested Faculty!");
        }
    }

    @Override
    public Mentorentitybean updateFaculty(Long id, Mentorentitybean mentorentitybean) {

        return mentorrepobean.findById(id)
        .map(data -> {
            data.setMentorName(mentorentitybean.getMentorName());
            data.setMentorCourseId(mentorentitybean.getMentorCourseId());
            return mentorrepobean.save(data);
        })
        .orElseThrow(() -> new RuntimeException("Error while updating the Faculty!"));
    }

    @Override
    public List<Mentorentitybean> getFaculty(Long courseId, String Date, String time) {
        List<Mentorentitybean> mentorentitybean = null;
        List<Mentorentitybean> returnedMentorentitybean = new ArrayList<>();
        try {
            mentorentitybean = mentorrepobean.findByMentorCourseId(courseId);

            if(mentorentitybean.isEmpty()){
                return returnedMentorentitybean;
            }
            
            for(Mentorentitybean i : mentorentitybean){
                Mentorapiresponsebean<Boolean> isBookedResponse = webclient.get()
                    .uri("http://localhost:8089/class/checkFacultyAvailability?facultyId=" 
                        + i.getMentorId() 
                        + "&scheduledDate=" + Date 
                        + "&timeSlot=" + time)
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<Mentorapiresponsebean<Boolean>>() {})
                    .block();
                    
                    if(isBookedResponse.getData()){
                        returnedMentorentitybean.add(i);
                    }
            }
            return returnedMentorentitybean;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while getting the requested Faculty for the course!");
        }
    }

    @Override
    public String getFacultyName(Long id) {
        Optional<Mentorentitybean> mbean = null;
        try {
            mbean =  mentorrepobean.findById(id);
            return mbean.get().getMentorName();
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve the faculty!!!");
        }
    }

    @Override
    public List<Long> getCoursesFaculties(Long courseId) {
        try {
            return null;
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve the faculties for a Course!!!");
        }
    }
    
}
