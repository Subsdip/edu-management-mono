package com.education.schedule.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import com.education.schedule.DTOs.Scheduleapiresponsebean;
import com.education.schedule.DTOs.Scheduleentityclassdtobean;
import com.education.schedule.DTOs.Scheduleentitydtobean;
import com.education.schedule.DTOs.Scheduleentityscorestatusbean;
import com.education.schedule.DTOs.Schedulestudentscorebean;
import com.education.schedule.DTOs.Studentsharedbean;
import com.education.schedule.DTOs.Studentsharedcourseupdatebean;
import com.education.schedule.Model.*;
import com.education.schedule.Repository.Querybean;
import com.education.schedule.Repository.Schedulerepobean;
import com.education.schedule.Repository.Schedulestudentrepobean;
import reactor.core.publisher.Mono;

@Service
public class Scheduleservicebean implements Scheduleserviceinterfacebean{

    private final Schedulerepobean schedulerepobean;
    private final Schedulestudentrepobean schedulestudentrepobean;
    private Querybean querybean;
    private WebClient webclient;
    private JavaMailSender javaMailSender;

    public Scheduleservicebean(Schedulerepobean schedulerepobean, Schedulestudentrepobean schedulestudentrepobean, Querybean querybean, WebClient webclient, JavaMailSender javaMailSender){
        this.schedulerepobean = schedulerepobean;
        this.schedulestudentrepobean = schedulestudentrepobean;
        this.querybean = querybean;
        this.webclient = webclient;
        this.javaMailSender = javaMailSender;
    }

    @Override
    public Scheduleentitybean ScheduleClass(Scheduleentitydtobean scheduleentitydtobean) {
        List<Long> studentIdList = null;
        try {
            
        if (scheduleentitydtobean == null) {
            throw new IllegalArgumentException("Schedule request cannot be null!");
        }

        studentIdList = scheduleentitydtobean.getClassStudentId();

        if (studentIdList == null || studentIdList.isEmpty()) {
            throw new RuntimeException("Student list cannot be empty!");
        }
        
        Scheduleentitybean savedClass = schedulerepobean.save(new Scheduleentitybean(scheduleentitydtobean.getSlotDate(), scheduleentitydtobean.getTimeSlot(), scheduleentitydtobean.getClassCourseId(), scheduleentitydtobean.getClassFacultyId(), scheduleentitydtobean.getClassStatus()));
        if(savedClass != null){
            for(Long i : studentIdList){
                schedulestudentrepobean.save(new Scheduleentitystudentbean(savedClass.getClassId(), savedClass.getClassCourseId(), i, null, "no", "no"));
            }
        }
        return savedClass;
        } catch (Exception e) {
            throw new RuntimeException("Error while adding a Class!");
        }
    }

    @Override
    public List<Scheduleentitybean> getAllClasses() {
        try {
            return schedulerepobean.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error while getting all Classes!");
        }
    }

    @Override
    public void removeClass(Long id) {
        try {
            schedulerepobean.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error while deleting the requested Class!");
        }
    }

    @Override
    public Scheduleentitybean updateClass(Long id, Scheduleentitybean scheduleentitybean) {

        return schedulerepobean.findById(id)
        .map(data -> {
            data.setClassStatus(scheduleentitybean.getClassStatus());
            return schedulerepobean.save(data);
        })
        .orElseThrow(() -> new RuntimeException("Error while updating the Class!"));
    }

    @Override
    public List<Long> getAllAvailableStudents(String scheduledDate, String timeSlot) {
        try {
            System.out.println(scheduledDate);
            System.out.println(timeSlot);
            List<Long> ss = querybean.getScheduledStudents(scheduledDate, timeSlot);

            System.out.println(ss);
            if(ss == null){
                return null;
            }

            String idsPath = ss.stream().map(String::valueOf).collect(Collectors.joining(", ")); 

            String url = "/student/getStudents/" + idsPath;

            Mono<Scheduleapiresponsebean> responseMono = webclient.get()
                .uri("http://localhost:8088" + url)
                .retrieve()
                .bodyToMono(Scheduleapiresponsebean.class);

            Scheduleapiresponsebean<List<?>> response = responseMono.block();

            if(response == null){
                return null;
            }

            return response.getData().stream().map(obj -> ((Integer)obj).longValue()).collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while getting all available students!!!");
        }
        
    }

    @Override
    public Scheduleentityclassdtobean getClass(Long id) {
        Scheduleentityclassdtobean scheduleentityclassdtobean = new Scheduleentityclassdtobean();
        List<Map<String,Object>> classDt = null;
        List<Scheduleentityscorestatusbean> studentScoreStatus = new ArrayList<>();
        List<Long> students = null;
        Long classCourseId = null;

        try {
            classDt = querybean.getClassDetail(id);
            for(Map<String,Object> i : classDt){
                for(Map.Entry<String,Object> j : i.entrySet()){
                    if(j.getKey().equals("E_CLASS_DATE")){
                        scheduleentityclassdtobean.setSlotDate(j.getValue()+"");
                    }
                    if(j.getKey().equals("E_CLASS_TIME_SLOT")){
                        scheduleentityclassdtobean.setTimeSlot(j.getValue()+"");
                    }
                    if(j.getKey().equals("E_CLASS_COURSE_ID")){
                        classCourseId = (Long) j.getValue();
                        String courseName = webclient.get().uri("http://localhost:8086/course/getCourseName/" + j.getValue()).retrieve().bodyToMono(String.class).block();
                        scheduleentityclassdtobean.setClassCourseName(courseName);
                    }
                    if(j.getKey().equals("E_CLASS_FACULTY_ID")){
                        String facultyName = webclient.get().uri("http://localhost:8087/mentor/getFacultyName/" + j.getValue()).retrieve().bodyToMono(String.class).block();
                        scheduleentityclassdtobean.setClassFacultyName(facultyName);
                    }
                    if(j.getKey().equals("E_CLASS_STATUS")){
                        scheduleentityclassdtobean.setStatus(j.getValue()+"");
                    }
                }
            }

            students = querybean.getClassStudents(id);

            String idsPath = students.stream().map(String::valueOf).collect(Collectors.joining(", ")); 

            String url = "/student/getStudentsNamesIds/" + idsPath;

            ResponseEntity<Scheduleapiresponsebean<List<Studentsharedbean>>> studentResponse = webclient.get()
                .uri("http://localhost:8088" + url)
                .retrieve()              
                .toEntity(new ParameterizedTypeReference<Scheduleapiresponsebean<List<Studentsharedbean>>>() {})
                .block();

                Scheduleapiresponsebean<List<Studentsharedbean>> responseBody = studentResponse.getBody();
 
                List<Studentsharedbean> studentList = responseBody != null ? responseBody.getData() : Collections.emptyList();

                scheduleentityclassdtobean.setClassStudent(studentList);

                for(Long i : students){
                    Map<String, Object> hm = querybean.getStudentCourseStatus(id, i.longValue(), classCourseId);
                    Integer score = (Integer) hm.get("score");
                    String completionStatus =  hm.get("completionStatus") + "";
                    studentScoreStatus.add(new Scheduleentityscorestatusbean(i, score, completionStatus, querybean.getMailSentStatus(id, i.longValue())));
                }
                
                scheduleentityclassdtobean.setStudentScoreStatus(studentScoreStatus);
                return scheduleentityclassdtobean;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error to retrive a class!!!");
        }
    }

    @Override
    public List<Studentsharedcourseupdatebean> updateClassScore(Schedulestudentscorebean schedulestudentscorebean) {
        List<Studentsharedcourseupdatebean> studentsharedcourseupdatebeans = null;
        List<Studentsharedcourseupdatebean> finalMailList = new ArrayList<>();
        try {
            if(querybean.updateClassStatus(schedulestudentscorebean.getClassId(), schedulestudentscorebean.getClassStatus())){
                studentsharedcourseupdatebeans = schedulestudentscorebean.getStudents();

                Long courseId = querybean.getCourseId(schedulestudentscorebean.getClassId());

                for(Studentsharedcourseupdatebean students : studentsharedcourseupdatebeans){
                    if(!querybean.updateStudentScoreStatus(students.getScore(), students.getCourseStatus(), schedulestudentscorebean.getClassId(), courseId, students.getId())){
                        throw new RuntimeException("Student score status not updated!!!");
                    }
                    finalMailList.add(new Studentsharedcourseupdatebean(students.getId(), students.getEmail(), students.getFirstName(), students.getLastName(), students.getCourseName(), students.getFacultyName(), students.getScore(), students.getCourseStatus(), students.getMailSentStatus()));
                }
            }
            return finalMailList;
        } catch (Exception e) {
            throw new RuntimeException("Error to retrive a class!!!");
        }
    }

    @Override
    @Async
    public CompletableFuture<Map<Boolean,String>> sendEmail(Long classId, List<Studentsharedcourseupdatebean> studentsharedcourseupdatebeans) {
        int count=0;
        Map<Boolean,String> isMailSent = new HashMap<>();
        try {
            for(Studentsharedcourseupdatebean mail : studentsharedcourseupdatebeans){
                Thread.sleep(1000);
                SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
                if(mail.getCourseStatus().equals("no")) continue;
                if(mail.getCourseStatus().equals("yes") && mail.getMailSentStatus().equals("yes")){
                    continue;
                }
                System.out.println(mail.getCourseStatus() + " - " + mail.getMailSentStatus());
                simpleMailMessage.setFrom("babai.puja3@gmail.com");
                simpleMailMessage.setTo(mail.getEmail());
                simpleMailMessage.setSubject("Eduterg Course Completion");
                simpleMailMessage.setText(getMailBody(mail.getFirstName() + " " + mail.getLastName(), mail.getCourseName(), mail.getFacultyName(), mail.getScore()));
                javaMailSender.send(simpleMailMessage);
                querybean.updateEmailSentStatus(classId, mail.getId());
                count++;

            }
            System.out.println(count + " -- Counting");    
            if(count > 0){
                isMailSent.put(true,"Y");
            }else{
                isMailSent.put(true,"N");
            }
            return CompletableFuture.completedFuture(isMailSent);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while sending Mail!!!");
        }
    }

    public String getMailBody(String studentName, String courseName, String facultyName, Integer score){

        return              
        "Dear " + studentName + ",\n\n" +
        "Congratulations on completing the course: " + courseName + ".\n" +
        "Your final score is: " + score + ".\n\n" +
        "This course was conducted by: " + facultyName + ".\n\n" +
        "We appreciate your dedication and hard work.\n\n" +
        "Best regards,\n" +
        "Your Eduterg Team";
    }

    @Override
    public Boolean checkFacultyAvailability(Long facultyId, String Date, String time) {
        try {
            return querybean.checkFacultyAvailability(facultyId, Date, time);
        } catch (Exception e) {
            throw new RuntimeException("Failed to check faculty availability!!");
        }
    }
}