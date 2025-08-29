package com.education.student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.education.student.Model.Studententitybean;

public interface Studentrepobean extends JpaRepository<Studententitybean,Long>{
    
}
