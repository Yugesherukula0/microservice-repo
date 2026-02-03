package com.org.studentservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.org.studentservice.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>{



}
