package com.education.email.Service;

import java.util.List;
import java.util.Map;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class Emailservicebean implements Emailserviceinterfacebean{

    private final JavaMailSender javaMailSender;
    private final SimpMessagingTemplate simpMessagingTemplate;

    public Emailservicebean(JavaMailSender javaMailSender, SimpMessagingTemplate simpMessagingTemplate) {
        this.javaMailSender = javaMailSender;
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @Override
    public String getMailBody(String studentName, String courseName, String facultyName, String date, String timeSlot) {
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
    @KafkaListener(topics = "schedule-email", groupId = "demo-group-email")
    public void sendClassScheduleEmail(List<Map<String, Object>> messaged) {
        String status = "Y";

        for(Map<String, Object> i : messaged){
            
            SimpleMailMessage message = new SimpleMailMessage();
                message.setFrom("babai.puja3@gmail.com");    
                message.setTo(i.get("email")+"");
                message.setSubject("Eduterg Course Completion");
                message.setText(getMailBody(
                    String.valueOf(i.get("firstName")) + " " + String.valueOf(i.get("lastName")),
                    String.valueOf(i.get("courseName")),
                    String.valueOf(i.get("facultyName")),
                    String.valueOf(i.get("date")),
                    String.valueOf(i.get("timeSlot"))
            ));

            try {
                javaMailSender.send(message);
            } catch (Exception e) {
                status = "N";
                e.printStackTrace();
                throw new RuntimeException("Failed to sent Email!!!");
            }
        }

        simpMessagingTemplate.convertAndSend("/email-topic/mail-status", status);

    }

    @Override
    //@KafkaListener
    public void sendCourseCompletionEmail(List<Map<String, Object>> messaged) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'sendCourseCompletionEmail'");
        // SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        //                 simpleMailMessage.setFrom("babai.puja3@gmail.com");
        //                 simpleMailMessage.setTo(mail.getEmail());
        //                 simpleMailMessage.setSubject("Eduterg Course Completion");
        //                 simpleMailMessage.setText(getMailBody(
        //                         mail.getFirstName() + " " + mail.getLastName(),
        //                         mail.getCourseName(),
        //                         mail.getFacultyName(),
        //                         mail.getScore()));
        //                 javaMailSender.send(simpleMailMessage);
    }

}
