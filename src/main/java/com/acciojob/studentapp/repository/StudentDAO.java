package com.acciojob.studentapp.repository;

import com.acciojob.studentapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentDAO extends JpaRepository<Student, Long> {
}
