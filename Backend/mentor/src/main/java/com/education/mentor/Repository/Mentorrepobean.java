package com.education.mentor.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.education.mentor.Model.Mentorentitybean;

public interface Mentorrepobean extends JpaRepository<Mentorentitybean,Long>{
    List<Mentorentitybean> findByMentorCourseId(Long mentorCourseId);
}
