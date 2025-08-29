package com.education.course.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.education.course.Model.Courseentitybean;

public interface Courserepobean extends JpaRepository<Courseentitybean,Long>{
    
}
