package com.education.schedule.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

@Repository
public class Querybean {

    private JdbcTemplate jdbcTemplate;

    public Querybean(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public List<Long> getScheduledStudents(String scheduledDate, String timeSlot){
        
        String sql = """
            SELECT tcs.e_student_class_booked_id 
            FROM edu_class.t_class tc, edu_class.t_class_student tcs
            WHERE tc.e_class_id = tcs.e_student_class_id
            and tc.e_class_date = ?
            AND tc.e_class_time_slot = ?
        """;

        try {
            return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> rs.getLong("e_student_class_booked_id"),
                scheduledDate,
                timeSlot); 
        } catch (Exception e) {
            return null;
        }                
    }

    @Transactional
    public List<Map<String,Object>> getClassDetail(Long id){
        
        String sql = "SELECT * FROM edu_class.t_class WHERE e_class_id = ?";

        try {
            return jdbcTemplate.queryForList(sql, id);
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrive class detail from Repo!!");
        }
    }

    @Transactional
    public List<Long> getClassStudents(Long id){
        
        String sql = "select tcs.e_student_class_booked_id from edu_class.t_class_student tcs where tcs.e_student_class_id = ?";

        try {
            
            List<Integer> bookedIds = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> rs.getInt("e_student_class_booked_id"),
                id
            );

            return bookedIds.stream().map(i -> ((Integer) i).longValue()).collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrive students detail for a class from Repo!!");
        }
    }

    @Transactional
    public Boolean updateClassStatus(Long id, String status){

        String sql = "update edu_class.t_class tc set tc.e_class_status = ? where tc.e_class_id = ?";
        
        try {
            int rowsAffected = jdbcTemplate.update(sql, status, id);
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to update Class Status in Repo!!");
        }

    }

    @Transactional
    public Long getCourseId(Long id){

        String sql = "select tc.e_class_course_id from edu_class.t_class tc where tc.E_CLASS_ID = ?";

        try {
            return jdbcTemplate.queryForObject(sql, Long.class,id);
        } catch (Exception e) {
            throw new RuntimeException("Failed to get course id in Repo!!");
        }
    }

    @Transactional
    public Boolean updateStudentScoreStatus(Integer score, String status, Long classId, Long classCourseId, Long classStudentId){

        String sql = """
                        update edu_class.t_class_student tcs
                        set tcs.E_STUDENT_CLASS_BOOKED_SCORE = ?, 
                        tcs.E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_STATUS = ?
                        where tcs.E_STUDENT_CLASS_ID = ?
                        and tcs.E_STUDENT_CLASS_COURSE_ID = ?
                        and tcs.E_STUDENT_CLASS_BOOKED_ID = ?
                    """;
        
        try {
            int rowsAffected = jdbcTemplate.update(sql, score, status, classId, classCourseId, classStudentId);
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to update Student score and course completion Status in Repo!!");
        }
    }

    @Transactional
    public Map<String, Object> getStudentCourseStatus(Long classId, Long classStudentId, Long classCourseId){

        String sql = """
                        select tcs.E_STUDENT_CLASS_BOOKED_SCORE, tcs.E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_STATUS
                        from edu_class.t_class_student tcs
                        where tcs.E_STUDENT_CLASS_ID = ?
                        and tcs.E_STUDENT_CLASS_COURSE_ID = ?
                        and tcs.E_STUDENT_CLASS_BOOKED_ID = ?
                    """;
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                    Map<String, Object> result = new HashMap<>();
                    result.put("score", rs.getInt("E_STUDENT_CLASS_BOOKED_SCORE"));
                    result.put("completionStatus", rs.getString("E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_STATUS"));
                    return result;
                }, classId, classCourseId, classStudentId);
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to fetch Student score and course completion Status in Repo!!");
        }
    }

    @Transactional
    public Boolean checkFacultyAvailability(Long facultyId, String Date, String time){

        String sql = """
                        select count(*) from edu_class.t_class tc
                        where tc.e_class_date = ?
                        and tc.e_class_time_slot = ?
                        and tc.e_class_faculty_id = ?
                    """;
        try {
            Integer count = jdbcTemplate.queryForObject(sql, Integer.class, Date,time,facultyId);
            System.out.println(count);
            if(count > 0) return false;
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Failed to get faculty availability details Repo!!");
        }
    }

    @Transactional
    public Boolean updateEmailSentStatus(Long classId, Long studentId){

        String sql = """
                    update edu_class.t_class_student tc
                    set tc.E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_MAIL_SENT_STATUS = 'yes'
                    where tc.E_STUDENT_CLASS_ID = ?
                    and tc.E_STUDENT_CLASS_BOOKED_ID = ?
                    """;

        try {
            Integer row = jdbcTemplate.update(sql, classId, studentId);
            if(row > 0) return true;
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Failed to update email sent status in repo!!!");
        }
    }

    @Transactional
    public String getMailSentStatus(Long classId, Long studentId){

        String sql = """
                    select tc.E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_MAIL_SENT_STATUS
                    from edu_class.t_class_student tc
                    where tc.E_STUDENT_CLASS_ID = ?
                    and tc.E_STUDENT_CLASS_BOOKED_ID = ?
                    """;

        try {
            return jdbcTemplate.queryForObject(sql, String.class, classId, studentId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to update email sent status in repo!!!");
        }
    }
}
