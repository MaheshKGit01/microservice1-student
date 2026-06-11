package com.elms.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.elms.student.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
