package com.education.schedule.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import com.education.schedule.DTOs.Scheduleentityclassdtobean;
import com.education.schedule.DTOs.Scheduleentitydtobean;
import com.education.schedule.DTOs.Schedulestudentscorebean;
import com.education.schedule.DTOs.Studentsharedcourseupdatebean;
import com.education.schedule.Model.Scheduleentitybean;

public interface Scheduleserviceinterfacebean {
    public Scheduleentitybean ScheduleClass(Scheduleentitydtobean scheduleentitydtobean);
    public List<Scheduleentitybean> getAllClasses();
    public void removeClass(Long id);
    public Scheduleentitybean updateClass(Long id, Scheduleentitybean scheduleentitybean);
    public List<Long> getAllAvailableStudents(String scheduledDate, String timeSlot);
    public Scheduleentityclassdtobean getClass(Long id);
    public List<Studentsharedcourseupdatebean> updateClassScore(Schedulestudentscorebean schedulestudentscorebean);
    public CompletableFuture<Map<Boolean,String>> sendEmail(Long classId, List<Studentsharedcourseupdatebean> studentsharedcourseupdatebeans);
    public Boolean checkFacultyAvailability(Long facultyId, String Date, String time);
}
