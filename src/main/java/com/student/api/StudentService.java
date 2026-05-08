package com.student.api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentService extends JpaRepository<Student, Integer> {
    
}
