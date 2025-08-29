package com.education.schedule.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class Querybean {

    private DatabaseClient databaseClient;

    public Querybean(DatabaseClient databaseClient){
        this.databaseClient = databaseClient;
    }

    public Flux<Long> getScheduledStudents(String scheduledDate, String timeSlot){
        
        String sql = """
            SELECT tcs.e_student_class_booked_id 
            FROM edu_class.t_class tc, edu_class.t_class_student tcs
            WHERE tc.e_class_id = tcs.e_student_class_id
            and tc.e_class_date = ?
            AND tc.e_class_time_slot = ?
        """;

        return databaseClient.sql(sql)
                .bind(0, scheduledDate)
                .bind(1, timeSlot)
                .map(row -> row.get("e_student_class_booked_id", Long.class))
                .all()
                .defaultIfEmpty(-1L)
                .onErrorResume(e -> {
                    return Mono.error(new RuntimeException("Failed to update Class Status in Repo!!"));
                });
    }

    public Mono<Map<String,Object>> getClassDetail(Long id){
        
        String sql = "SELECT * FROM edu_class.t_class WHERE e_class_id = ?";

        return databaseClient.sql(sql)
                .bind(0, id)
                .fetch()
                .one()
                .onErrorResume(e -> {
                    e.printStackTrace();
                    return Mono.error(new RuntimeException("Failed to retrieve with class Id in Repo!!"));
                });
    }

    public Mono<List<Long>> getClassStudents(Long id){
        
        String sql = "select tcs.e_student_class_booked_id from edu_class.t_class_student tcs where tcs.e_student_class_id = ?";
        System.out.println(id);
        return databaseClient.sql(sql)
                .bind(0, id)
                .map(row -> row.get("e_student_class_booked_id", Long.class))
                .all()
                .collectList()
                .onErrorResume(e -> {
                    return Mono.error(new RuntimeException("Failed to get class students in Repo!!"));
                });
    }

    public Mono<Boolean> updateClassStatus(Long id, String status){

        String sql = "update edu_class.t_class tc set tc.e_class_status = ? where tc.e_class_id = ?";
        
        return databaseClient.sql(sql)
                .bind(0, status)
                .bind(1, id)
                .fetch()
                .rowsUpdated()
                .map(rowsAffected -> rowsAffected > 0)
                .onErrorResume(e -> {
                    return Mono.error(new RuntimeException("Failed to update Class Status in Repo!!"));
                });
    }

    public Mono<Long> getCourseId(Long id){

        String sql = "select tc.e_class_course_id from edu_class.t_class tc where tc.E_CLASS_ID = ?";

        return databaseClient.sql(sql)
                .bind(0, id)
                .map(row -> row.get("e_class_course_id", Long.class))
                .one()
                .onErrorResume(e -> Mono.error(new RuntimeException("Failed to fetch course Id in Repo!!!")));
    }

    public Mono<Boolean> updateStudentScoreStatus(Integer score, String status, Long classId, Long classCourseId, Long classStudentId){

        String sql = """
                        update edu_class.t_class_student tcs
                        set tcs.E_STUDENT_CLASS_BOOKED_SCORE = ?, 
                        tcs.E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_STATUS = ?
                        where tcs.E_STUDENT_CLASS_ID = ?
                        and tcs.E_STUDENT_CLASS_COURSE_ID = ?
                        and tcs.E_STUDENT_CLASS_BOOKED_ID = ?
                    """;
        
        
        return databaseClient.sql(sql)
                .bind(0, score)
                .bind(1, status)
                .bind(2, classId)
                .bind(3, classCourseId)
                .bind(4, classStudentId)
                .fetch()
                .rowsUpdated()
                .map(rowsAffected -> rowsAffected > 0)
                .onErrorResume(e -> {
                    return Mono.error(new RuntimeException("Failed to update Student score and course completion Status in Repo!!"));
                });

    }

    public Mono<Map<String, Object>> getStudentCourseStatus(Long classId, Long classStudentId, Long classCourseId){

        String sql = """
                        select tcs.E_STUDENT_CLASS_BOOKED_SCORE, tcs.E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_STATUS
                        from edu_class.t_class_student tcs
                        where tcs.E_STUDENT_CLASS_ID = ?
                        and tcs.E_STUDENT_CLASS_COURSE_ID = ?
                        and tcs.E_STUDENT_CLASS_BOOKED_ID = ?
                    """;

        return databaseClient.sql(sql)
                .bind(0, classId)
                .bind(1, classCourseId)
                .bind(2, classStudentId)
                .map(row -> {
                    
                    Integer score = Optional.ofNullable(row.get("E_STUDENT_CLASS_BOOKED_SCORE", Integer.class)).orElse(-1);
                    String completionStatus = row.get("E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_STATUS", String.class);
                    
                    Map<String, Object> result = new HashMap<>();
                    result.put("score", score);
                    result.put("completionStatus", completionStatus);

                    return result;
                })
                .one()
                .onErrorResume(e -> {
                    e.printStackTrace();
                    return Mono.error(new RuntimeException("Failed to fetch Student score and course completion Status in Repo!!"));
                });
    }

    public Mono<Boolean> checkFacultyAvailability(Long facultyId, String Date, String time){

        String sql = """
                        select count(*) from edu_class.t_class tc
                        where tc.e_class_date = ?
                        and tc.e_class_time_slot = ?
                        and tc.e_class_faculty_id = ?
                    """;
        
        return databaseClient.sql(sql)
                .bind(0, Date)
                .bind(1, time)
                .bind(2, facultyId)
                .map(row -> row.get(0, Long.class))
                .one()
                .map(count -> count!=null && count==0L)
                .defaultIfEmpty(false)
                .onErrorResume(e -> Mono.error(new RuntimeException("Failed to fetch faculty availibility status in Repo!!")));

    }

    public Mono<Boolean> updateEmailSentStatus(Long classId, Long studentId){

        String sql = """
                    update edu_class.t_class_student tc
                    set tc.E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_MAIL_SENT_STATUS = 'yes'
                    where tc.E_STUDENT_CLASS_ID = ?
                    and tc.E_STUDENT_CLASS_BOOKED_ID = ?
                    """;

        return databaseClient.sql(sql)
                .bind(0, classId)
                .bind(1, studentId)
                .fetch()
                .rowsUpdated()
                .doOnNext(row -> {
                    System.out.println("Rows effected --> " + row);
                })
                .map(row -> row > 0)
                .onErrorResume(e -> {
                    return Mono.error(new RuntimeException("Failed to update Student email Status in Repo!!"));
                });
    }

    public Mono<String> getMailSentStatus(Long classId, Long studentId){

        String sql = """
                    select tc.E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_MAIL_SENT_STATUS
                    from edu_class.t_class_student tc
                    where tc.E_STUDENT_CLASS_ID = ?
                    and tc.E_STUDENT_CLASS_BOOKED_ID = ?
                    """;

        
        return databaseClient.sql(sql)
                .bind(0, classId)
                .bind(1, studentId)
                .map((row, metadata) -> row.get("E_STUDENT_CLASS_BOOKED_COURSE_COMPLETION_MAIL_SENT_STATUS", String.class))
                .one()
                .onErrorResume(e -> Mono.error(new RuntimeException("Failed to get Mail status in Repo")));

    }
}