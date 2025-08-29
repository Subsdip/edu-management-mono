package com.education.student.Repository;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.education.student.DTOs.Studentsharedbean;

@Repository
public class Querybean {
    
    private JdbcTemplate jdbcTemplate;

    public Querybean(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Long> getScheduledStudents(List<Long> ids){
        
        String placeholders = ids.stream()
                                .map(id -> "?")
                                .collect(Collectors.joining(", "));

        String sql = String.format("""
            SELECT ts.e_student_id FROM edu_student.t_student ts
            WHERE ts.e_student_id NOT IN (%s)
        """, placeholders);

        return jdbcTemplate.query(
            sql,
            (rs, rowNum) -> rs.getLong("e_student_id"),
            ids.toArray()
        );
    }

    public List<String> getAllStudentNames(List<Long> id){

        String placeholders = id.stream()
                                .map(ids -> "?")
                                .collect(Collectors.joining(", "));

        String sql = String.format("SELECT e_student_first_name, e_student_last_name FROM edu_student.t_student WHERE e_student_id IN (%s)", placeholders);

        return jdbcTemplate.query(
            sql,
            (rs, rowNum) -> rs.getString("e_student_first_name") + " " + rs.getString("e_student_last_name"),
            id.toArray()
        );
    }

    public List<Studentsharedbean> getAllStudentNamesIds(List<Long> id){

        String placeholders = id.stream()
                                .map(ids -> "?")
                                .collect(Collectors.joining(", "));

        String sql = String.format("select * from edu_student.t_student WHERE e_student_id IN (%s)", placeholders);
        
        
        try {
            return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Studentsharedbean(
                    rs.getLong("e_student_id"),
                    rs.getString("e_student_email"),
                    rs.getString("e_student_first_name"),
                    rs.getString("e_student_last_name")
                ),
                id.toArray()
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch Student resultset from repo!!!");
        }
    }

}
