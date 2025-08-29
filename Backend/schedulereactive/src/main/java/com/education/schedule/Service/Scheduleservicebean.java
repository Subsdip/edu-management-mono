package com.education.schedule.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.web.reactive.function.client.WebClient;
import com.education.schedule.DTOs.Scheduleallclassesbean;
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
import com.education.schedule.Service.Kafka.Producer.Scheduleproducerbean;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import reactor.util.function.Tuples;

@Service
public class Scheduleservicebean implements Scheduleserviceinterfacebean {

    private final Schedulerepobean schedulerepobean;
    private final Schedulestudentrepobean schedulestudentrepobean;
    private Querybean querybean;
    private WebClient webclient;
    private JavaMailSender javaMailSender;
    private TransactionalOperator transactionalOperator;
    @Autowired
    private Scheduleproducerbean scheduleproducerbean;

    public Scheduleservicebean(Schedulerepobean schedulerepobean, Schedulestudentrepobean schedulestudentrepobean,
            Querybean querybean, WebClient webclient, JavaMailSender javaMailSender, TransactionalOperator transactionalOperator) {
        this.schedulerepobean = schedulerepobean;
        this.schedulestudentrepobean = schedulestudentrepobean;
        this.querybean = querybean;
        this.webclient = webclient;
        this.javaMailSender = javaMailSender;
        this.transactionalOperator = transactionalOperator;
    }

    @Override
    public Mono<Scheduleentitybean> ScheduleClass(Scheduleentitydtobean scheduleentitydtobean) {

        if (scheduleentitydtobean == null) {
            return Mono.error(new RuntimeException("Schedule request cannot be null!"));
        }

        List<Long> studentIdList = scheduleentitydtobean.getClassStudentId();
        if (studentIdList == null || studentIdList.isEmpty()) {
            return Mono.error(new RuntimeException("Student list cannot be empty!"));
        }

        Scheduleentitybean scheduleEntity = new Scheduleentitybean(
                scheduleentitydtobean.getSlotDate(),
                scheduleentitydtobean.getTimeSlot(),
                scheduleentitydtobean.getClassCourseId(),
                scheduleentitydtobean.getClassFacultyId(),
                scheduleentitydtobean.getClassStatus());
        
        return transactionalOperator.transactional(schedulerepobean.save(scheduleEntity)
                // .map(classs -> {
                //     scheduleserviceelasticsearchinterfacebean.indexClassByTime(Scheduleentityelastic.toElastic(classs));
                //     return classs;
                // })
                .flatMap(savedClass -> {
                    return Flux.fromIterable(studentIdList)
                            .flatMap(studentId -> {
                                Scheduleentitystudentbean studentEntity = new Scheduleentitystudentbean(
                                        savedClass.getClassId(),
                                        savedClass.getClassCourseId(),
                                        studentId,
                                        null,
                                        "no",
                                        "no");
                                return schedulestudentrepobean.save(studentEntity);
                            })
                            .then(Mono.just(savedClass));
                })
                .onErrorResume(e -> Mono.error(new RuntimeException("Failed to schedule class in service bean!")))
        );

    }

    @Override
    public Flux<Scheduleentitybean> getAllClasses() {
        return schedulerepobean.findAll().onErrorResume(
                e -> Mono.error(new RuntimeException("Error while retrieving all classes in service bean!!!")));
    }

    @Override
    public Mono<Void> removeClass(Long id) {

        return schedulerepobean.deleteById(id)
                .onErrorResume(e -> Mono.error(new RuntimeException("Failed to remove class in service bean!!")));
    }

    @Override
    public Mono<Scheduleentitybean> updateClass(Long id, Scheduleentitybean scheduleentitybean) {

        return schedulerepobean.findById(id)
                .flatMap(data -> {
                    data.setClassStatus(scheduleentitybean.getClassStatus());
                    return schedulerepobean.save(data);
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Class not found with id: " + id)))
                .onErrorResume(e -> Mono.error(new RuntimeException("Error while updating the Class!")));
    }

    @Override
    public Mono<List<Long>> getAllAvailableStudents(String scheduledDate, String timeSlot) {

        return querybean.getScheduledStudents(scheduledDate, timeSlot)
                .collectList()
                .flatMap(studentIds -> {
                    if (studentIds.isEmpty()) {
                        return Mono.just(Collections.emptyList());
                    }

                    String idsPath = studentIds.stream().map(String::valueOf).collect(Collectors.joining(", "));

                    String url = "http://localhost:8088/student/getStudents/" + idsPath;

                    return webclient.get()
                            .uri(url)
                            .retrieve()
                            .bodyToMono(new ParameterizedTypeReference<Scheduleapiresponsebean<List<Object>>>() {
                            })
                            .map(response -> response.getData().stream()
                                    .map(obj -> ((Integer) obj).longValue())
                                    .collect(Collectors.toList()))
                            .onErrorResume(e -> Mono.error(new RuntimeException(
                                    "Failed to retrive all available students in service bean!!!")));
                });

    }

    @Override
    public Mono<Scheduleentityclassdtobean> getClass(Long id) {   

        return querybean.getClassDetail(id)
                .flatMap(map -> {
                    Scheduleentityclassdtobean scheduleentityclassdtobean = new Scheduleentityclassdtobean();
                        Long tempClassCourseId = null, tempClassFacultyId = null;

                    for (Map.Entry<String, Object> j : map.entrySet()) {
                            if (j.getKey().equals("E_CLASS_DATE")) {
                                scheduleentityclassdtobean.setSlotDate(j.getValue() + "");
                            }
                            if (j.getKey().equals("E_CLASS_TIME_SLOT")) {
                                scheduleentityclassdtobean.setTimeSlot(j.getValue() + "");
                            }
                            if (j.getKey().equals("E_CLASS_COURSE_ID")) {
                                tempClassCourseId = (Long) j.getValue();
                            }
                            if (j.getKey().equals("E_CLASS_FACULTY_ID")) {
                                tempClassFacultyId = (Long) j.getValue();
                            }
                            if (j.getKey().equals("E_CLASS_STATUS")) {
                                scheduleentityclassdtobean.setStatus(j.getValue() + "");
                            }
                        }

                        return Mono.zip(
                                    Mono.just(scheduleentityclassdtobean),
                                    Mono.just(tempClassCourseId),
                                    Mono.just(tempClassFacultyId)
                            );
                    })
                    .flatMap(tuples -> {
                        Scheduleentityclassdtobean bean = tuples.getT1();
                        Long courseId = tuples.getT2();
                        Long facultyId = tuples.getT3();

                        return Mono.zip(webclient.get()
                        .uri("http://localhost:8086/course/getCourseName/" + courseId)
                        .retrieve()
                        .bodyToMono(String.class),
                         webclient.get()
                        .uri("http://localhost:8087/mentor/getFacultyName/" + facultyId)
                        .retrieve()
                        .bodyToMono(String.class))
                        .map(tuple -> {
                            bean.setClassCourseName(tuple.getT1());
                            bean.setClassFacultyName(tuple.getT2());

                            return Tuples.of(bean, courseId);
                        });
                    })
                .flatMap(tuples -> {
                    Scheduleentityclassdtobean bean = tuples.getT1();
                    Long courseId = tuples.getT2();

                    return querybean.getClassStudents(id)
                            .flatMap(studentList -> {

                                String idsPath = studentList.stream().map(String::valueOf).collect(Collectors.joining(", "));
                                String url = "/student/getStudentsNamesIds/" + idsPath;

                                Mono<List<Studentsharedbean>> studentResponse = webclient
                                        .get()
                                        .uri("http://localhost:8088" + url)
                                        .retrieve()
                                        .bodyToMono(
                                                new ParameterizedTypeReference<Scheduleapiresponsebean<List<Studentsharedbean>>>() {
                                                }).map(Scheduleapiresponsebean::getData);

                                Mono<List<Scheduleentityscorestatusbean>> studentScoreStatusList = Flux.fromIterable(studentList)
                                        .flatMap(studentId -> {
                                            Mono<Integer> score = querybean
                                                    .getStudentCourseStatus(id, studentId, courseId)
                                                    .map(i -> (Integer) i.get("score"));
                                            Mono<String> status = querybean
                                                    .getStudentCourseStatus(id, studentId, courseId)
                                                    .map(i -> String.valueOf(i.get("completionStatus")));
                                            Mono<String> mailSentStatus = querybean.getMailSentStatus(id, studentId);
                                            return Mono.zip(score, status, mailSentStatus)
                                                    .map(tuple -> new Scheduleentityscorestatusbean(studentId,
                                                            tuple.getT1(), tuple.getT2(), tuple.getT3()));
                                        })
                                        .collectList();

                                    return Mono.zip(studentResponse, studentScoreStatusList)
                                        .map(tuple -> {
                                            bean.setClassStudent(tuple.getT1());
                                            bean.setStudentScoreStatus(tuple.getT2());

                                            return bean;
                                        });
                            });
                });
    }

    @Override
    public Mono<List<Studentsharedcourseupdatebean>> updateClassScore(
            Schedulestudentscorebean schedulestudentscorebean) {

        return transactionalOperator.transactional(querybean
                .updateClassStatus(schedulestudentscorebean.getClassId(), schedulestudentscorebean.getClassStatus())
                .flatMap(statusUpdated -> {
                    if (!statusUpdated) {
                        return Mono.error(new RuntimeException("Class status not updated!"));
                    }

                    List<Studentsharedcourseupdatebean> students = schedulestudentscorebean.getStudents();
                    return querybean.getCourseId(schedulestudentscorebean.getClassId())
                            .flatMap(courseId -> Flux.fromIterable(students)
                                    .flatMap(student -> querybean.updateStudentScoreStatus(
                                            student.getScore(),
                                            student.getCourseStatus(),
                                            schedulestudentscorebean.getClassId(),
                                            courseId,
                                            student.getId())
                                            .flatMap(success -> {
                                                if (!success) {
                                                    return Mono.error(new RuntimeException(
                                                            "Student score status not updated for ID: "
                                                                    + student.getId()));
                                                }
                                                Studentsharedcourseupdatebean updatedBean = new Studentsharedcourseupdatebean(
                                                        student.getId(),
                                                        student.getEmail(),
                                                        student.getFirstName(),
                                                        student.getLastName(),
                                                        student.getCourseName(),
                                                        student.getFacultyName(),
                                                        student.getScore(),
                                                        student.getCourseStatus(),
                                                        student.getMailSentStatus());
                                                return Mono.just(updatedBean);
                                            }), 10)
                                    .collectList());
                })
                .onErrorResume(e -> {
                    e.printStackTrace();
                    return Mono.error(new RuntimeException("Error to update class score!"));
                }));

    }

    @Override
    public Mono<Map<Boolean, String>> sendEmail(Long classId,
            List<Studentsharedcourseupdatebean> studentsharedcourseupdatebeans) {

        return transactionalOperator.transactional(Flux.fromIterable(studentsharedcourseupdatebeans)
                .filter(mail -> mail.getCourseStatus().equals("yes") && mail.getMailSentStatus().equals("no"))
                .flatMap(mail -> {
                    return Mono.fromRunnable(() -> {
                        List<LinkedHashMap<String, String>> studentsList = new ArrayList<>();
                        LinkedHashMap<String, String> details = new LinkedHashMap<>();
                        details.put("email", mail.getEmail());
                        details.put("firstName", mail.getFirstName());
                        details.put("lastName", mail.getLastName());
                        details.put("courseName", mail.getCourseName());
                        details.put("facultyName", mail.getFacultyName());
                        details.put("score", String.valueOf(mail.getScore()));
                        studentsList.add(details);
                        scheduleproducerbean.produceCourseCompletionEmail(studentsList);
                    })
                    .subscribeOn(Schedulers.boundedElastic())
                    .then(querybean.updateEmailSentStatus(classId, mail.getId()));
                })
                .collectList()
                .map(sentList -> {
                    Map<Boolean, String> result = new HashMap<>();
                    result.put(true, sentList.isEmpty() ? "N" : "Y");
                    return result;
                })
                .onErrorResume(e -> {
                    e.printStackTrace();
                    return Mono.error(new RuntimeException("Error while sending Mail!!!"));
                }));

    }

    @Override
    public Mono<Map<Boolean, String>> sendEmailSchedule(String date, String timeSlot, List<Studentsharedcourseupdatebean> students) {
        
        return Mono.fromCallable(() -> {
            List<LinkedHashMap<String, String>> studentsList = new ArrayList<>(students.size());
            for (Studentsharedcourseupdatebean s : students) {
                LinkedHashMap<String, String> details = new LinkedHashMap<>();
                details.put("date", date);
                details.put("timeSlot", timeSlot);
                details.put("email", s.getEmail());
                details.put("firstName", s.getFirstName());
                details.put("lastName", s.getLastName());
                details.put("courseName", s.getCourseName());
                details.put("facultyName", s.getFacultyName());
                studentsList.add(details);
            }

            scheduleproducerbean.produceScheduleEmail(studentsList);
            return true; 
        })
        .subscribeOn(Schedulers.boundedElastic()) 
        .map(allSent -> {
            Map<Boolean, String> result = new HashMap<>();
            result.put(allSent, allSent ? "Y" : "N");
            return result;
        })
        .onErrorResume(e -> Mono.error(new RuntimeException("Error in sending scheduling email", e)));

    }

    public String getMailBodyScheduleClass(String studentName, String courseName, String facultyName, String date, String timeSlot) {

        return "Dear " + studentName + ",\n\n" +
                "You Class is scheduled on: " + date + ".\n" +
                "Time Slot: " + timeSlot + ".\n\n" +
                "Course Name is: " + courseName + ".\n\n" +
                "Class conducted by: " + facultyName + ".\n\n" +
                "We appreciate your dedication and hard work.\n\n" +
                "Best regards,\n" +
                "Your Eduterg Team";
    }

    public String getMailBody(String studentName, String courseName, String facultyName, Integer score) {

        return "Dear " + studentName + ",\n\n" +
                "Congratulations on completing the course: " + courseName + ".\n" +
                "Your final score is: " + score + ".\n\n" +
                "This course was conducted by: " + facultyName + ".\n\n" +
                "We appreciate your dedication and hard work.\n\n" +
                "Best regards,\n" +
                "Your Eduterg Team";
    }

    @Override
    public Mono<Boolean> checkFacultyAvailability(Long facultyId, String Date, String time) {

        return transactionalOperator.transactional(querybean.checkFacultyAvailability(facultyId, Date, time).onErrorResume(
                e -> {
                    return Mono.error(new RuntimeException("Failed to check faculty availability in service bean!!!",e));
                })
        );
    }

    @Override
    public Mono<List<Scheduleallclassesbean>> searchAllClasses(String date, String timeSlot) {
        Flux<Scheduleentitybean> classBean = null;
        
        if(date != null && timeSlot != null){
            classBean = schedulerepobean.findBySlotDateAndTimeSlot(date, timeSlot);
        }else if(date != null){
            classBean = schedulerepobean.findBySlotDate(date);
        }else if(timeSlot != null){
            classBean = schedulerepobean.findByTimeSlot(timeSlot);
        }else{
            classBean = schedulerepobean.findAll().skip(0*8).take(8);
        }

        Flux<Scheduleallclassesbean> lm = classBean.flatMap(bean -> {
            Scheduleallclassesbean scheduleallclassesbean = new Scheduleallclassesbean();
            scheduleallclassesbean.setDate(bean.getSlotDate());
            scheduleallclassesbean.setSlotTime(bean.getTimeSlot());
            scheduleallclassesbean.setClassId(bean.getClassId());
            scheduleallclassesbean.setClassStatus(bean.getClassStatus());
            
            Mono<String> getCourseNameMono = webclient.get()    
                                                .uri("http://localhost:8086/course/getCourseName/" + bean.getClassCourseId())
                                                .retrieve()
                                                .bodyToMono(String.class);

            Mono<String> getFacultyNameMono = webclient.get()    
                                                .uri("http://localhost:8087/mentor/getFacultyName/" + bean.getClassFacultyId())
                                                .retrieve()
                                                .bodyToMono(String.class);   
                                                
            return Mono.zip(getCourseNameMono, getFacultyNameMono)
                    .map(tuples -> {
                        String courseName = tuples.getT1();
                        String facultyName = tuples.getT2();

                        scheduleallclassesbean.setCourseName(courseName);
                        scheduleallclassesbean.setFacultyName(facultyName);

                        return scheduleallclassesbean;
                    }); 
        })
        .flatMap(bean -> {
            return schedulestudentrepobean.findByClassId(bean.getClassId())
                .collectList()
                .map(studentIdsList -> {
                    List<Long> list = studentIdsList.stream().map(Scheduleentitystudentbean::getClassStudentBookedId).collect(Collectors.toList());
                    bean.setStudentIds(list);
                    return bean;
                });
        }).onErrorResume(e -> {
            e.printStackTrace();
            return Mono.error(new RuntimeException("Failed to fatch all classes!!!"));
        });
        
        return lm.collectList();
    }
}
